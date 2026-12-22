import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { map, Observable, retry, throwError, timer } from 'rxjs';
import { Product } from '../common/product';
import { ProductCategory } from '../common/product-category';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
 
  
  private baseUrl=environment.luv2shopApiUrl+'/products';
  private categoryUrl=environment.luv2shopApiUrl+'/product-category';
  constructor(private httpClient:HttpClient) { }


  getProduct(theProductId:number):Observable<Product>{
    const productUrl=`${this.baseUrl}/${theProductId}`;
    return this.httpClient.get<Product>(productUrl);
  }


  getProductListPaginate(thePage:number,thePageSize:number,theCategoryId:number):Observable<GetResponseProducts>{

    const searchUrl=`${this.baseUrl}/search/findByCategoryId?id=${theCategoryId}`+`&page=${thePage}&size=${thePageSize}`;



    // return this.httpClient.get<GetResponseProducts>(searchUrl).pipe(
    //   map(response => response._embedded.products)
    // );
    return this.httpClient.get<GetResponseProducts>(searchUrl);
  }






  getProductList(theCategoryId:number):Observable<Product[]>{

    const searchUrl=`${this.baseUrl}/search/findByCategoryId?id=${theCategoryId}`;



    // return this.httpClient.get<GetResponseProducts>(searchUrl).pipe(
    //   map(response => response._embedded.products)
    // );
    return this.getProducts(searchUrl)
  }


   searchProducts(theKeyword: string):Observable<Product[]> {
    const searchUrl=`${this.baseUrl}/search/findByNameContaining?name=${theKeyword}`;



    return this.getProducts(searchUrl)
  }



searchProductsPaginate(thePage:number,thePageSize:number,theKeyword:string):Observable<GetResponseProducts>{

    const searchUrl=`${this.baseUrl}/search/findByNameContaining?name=${theKeyword}`+`&page=${thePage}&size=${thePageSize}`;



    // return this.httpClient.get<GetResponseProducts>(searchUrl).pipe(
    //   map(response => response._embedded.products)
    // );
    return this.httpClient.get<GetResponseProducts>(searchUrl);
  }







  private getProducts(searchUrl:string):Observable<Product[]>{
    return this.httpClient.get<GetResponseProducts>(searchUrl).pipe(map(response=> response._embedded.products))
  }





  getProductCategories():Observable<ProductCategory[]> {
     return this.httpClient.get<GetResponseProductsCategory>(this.categoryUrl).pipe(
      retry({
        count: 2,
        delay: (error: HttpErrorResponse, attempt) =>
          error.status === 0 || error.status === 408 || error.status === 429 || error.status >= 500
            ? timer(attempt * 1500)
            : throwError(() => error)
      }),
      map(response => response._embedded.productCategory ?? [])
    );
  }





}

export interface GetResponseProducts{
  _embedded:{
    products:Product[];
  },
  page:{
    size:number,
    totalElements:number,
    totalPages:number,
    number:number
  }
}


interface GetResponseProductsCategory{
  _embedded:{
    productCategory:ProductCategory[];
  }
}
