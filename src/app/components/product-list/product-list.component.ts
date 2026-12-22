import { Component, OnInit, OnDestroy } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { Observable, Subscription, retry, throwError, timer } from 'rxjs';
import { ProductService, GetResponseProducts } from '../../services/product.service';
import { Product } from '../../common/product';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { NgbPaginationModule } from '@ng-bootstrap/ng-bootstrap';
import { CartItem } from '../../common/cart-item';
import { CartService } from '../../services/cart.service';

@Component({
  selector: 'app-product-list',
  imports: [CommonModule,RouterModule,NgbPaginationModule],
  templateUrl: './product-list-grid.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit, OnDestroy {
  products: Product[] = [];
  loading = true;
  loadError = false;
  private productRequest?: Subscription;
  private routeSubscription?: Subscription;
  currentCategoryId:number=5;
  previousCategoryId: number=1;
  searchMode:boolean=false;


  thePageNumber:number=1;
  thePageSize:number=5;
  theTotalElements:number=0;

  previousKeyword: string="";
  

  constructor(private productService:ProductService,private cartService:CartService,private route:ActivatedRoute){}
    ngOnInit(){
      this.routeSubscription = this.route.paramMap.subscribe(()=>{
        this.listProducts();
      })
    
  }
  ngOnDestroy(): void {
    this.routeSubscription?.unsubscribe();
    this.productRequest?.unsubscribe();
  }

  listProducts(){
    this.searchMode=this.route.snapshot.paramMap.has('keyword');
    if(this.searchMode){
      this.handleSearchProducts();
    }

    else{
      this.handleListProducts();
    }
    
  }
  handleSearchProducts(){
    const theKeyword:string=this.route.snapshot.paramMap.get('keyword')!;


    if(this.previousKeyword!=theKeyword){
      this.thePageNumber=1;
    }
    this.previousKeyword=theKeyword;
    console.log(`keyword=${theKeyword},thePageNumber=${this.thePageNumber}`);
    
    this.loadProducts(this.productService.searchProductsPaginate(this.thePageNumber-1,this.thePageSize,theKeyword));
  }
  handleListProducts(){
const hasCategoryId:boolean=this.route.snapshot.paramMap.has('id');

    if(hasCategoryId){
      this.currentCategoryId=+this.route.snapshot.paramMap.get('id')!;
    }
    else{
      this.currentCategoryId=1;
    }










    if(this.previousCategoryId!=this.currentCategoryId){
      this.thePageNumber=1;
    }



    this.previousCategoryId=this.currentCategoryId;
    console.log(`currentCategoryId=${this.currentCategoryId},thePageNumber=${this.thePageNumber}`);
    

    this.loadProducts(this.productService.getProductListPaginate(this.thePageNumber-1,this.thePageSize,this.currentCategoryId));
  }

  updatePageSize(pageSize:string){
    this.thePageSize=+pageSize;
    this.thePageNumber=1;
    this.listProducts();
  }

  private loadProducts(request: Observable<GetResponseProducts>): void {
    this.productRequest?.unsubscribe();
    this.loading = true;
    this.loadError = false;
    this.products = [];

    this.productRequest = request.pipe(
      retry({
        count: 2,
        delay: (error: HttpErrorResponse, attempt) =>
          error.status === 0 || error.status === 408 || error.status === 429 ||
          error.status >= 500
            ? timer(attempt * 1500)
            : throwError(() => error)
      })
    ).subscribe({
      next: data => {
        this.products = data._embedded?.products ?? [];
        this.thePageNumber = data.page.number + 1;
        this.thePageSize = data.page.size;
        this.theTotalElements = data.page.totalElements;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.loadError = true;
      }
    });
  }
  addToCart(theProduct:Product){
    console.log(`Adding to cart :${theProduct.name},${theProduct.unitPrice}`);
    
    const theCartItem=new CartItem(theProduct);
    this.cartService.addToCart(theCartItem);
  }

}
