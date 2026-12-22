import { fakeAsync, tick } from '@angular/core/testing';
import { HttpErrorResponse } from '@angular/common/http';
import { ActivatedRoute, convertToParamMap } from '@angular/router';
import { BehaviorSubject, defer, of, Subject, throwError } from 'rxjs';
import { ProductListComponent } from './product-list.component';
import { GetResponseProducts, ProductService } from '../../services/product.service';
import { CartService } from '../../services/cart.service';

describe('ProductListComponent catalog loading', () => {
  let component: ProductListComponent;
  let products: jasmine.SpyObj<ProductService>;
  const empty: GetResponseProducts = {
    _embedded: { products: [] },
    page: { number: 0, size: 5, totalElements: 0, totalPages: 0 }
  };

  beforeEach(() => {
    products = jasmine.createSpyObj<ProductService>('ProductService', ['getProductListPaginate']);
    const params = convertToParamMap({});
    const route = { paramMap: new BehaviorSubject(params), snapshot: { paramMap: params } } as unknown as ActivatedRoute;
    component = new ProductListComponent(products, {} as CartService, route);
  });

  afterEach(() => component.ngOnDestroy());

  it('distinguishes a pending request from a successful empty result', () => {
    const result = new Subject<GetResponseProducts>();
    products.getProductListPaginate.and.returnValue(result);
    component.ngOnInit();
    expect(component.loading).toBeTrue();
    expect(component.loadError).toBeFalse();

    result.next(empty);
    expect(component.loading).toBeFalse();
    expect(component.loadError).toBeFalse();
    expect(component.products).toEqual([]);
  });

  it('shows an error for a non-retryable HTTP failure', () => {
    products.getProductListPaginate.and.returnValue(
      throwError(() => new HttpErrorResponse({ status: 400 }))
    );
    component.ngOnInit();
    expect(component.loadError).toBeTrue();
    expect(component.loading).toBeFalse();
  });

  it('recovers from a transient 503 without a page reload', fakeAsync(() => {
    let attempts = 0;
    products.getProductListPaginate.and.returnValue(
      defer(() => ++attempts === 1
        ? throwError(() => new HttpErrorResponse({ status: 503 }))
        : of(empty))
    );
    component.ngOnInit();
    expect(component.loading).toBeTrue();
    tick(1500);
    expect(attempts).toBe(2);
    expect(component.loading).toBeFalse();
    expect(component.loadError).toBeFalse();
  }));
});
