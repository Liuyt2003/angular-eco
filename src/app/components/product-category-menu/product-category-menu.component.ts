import { Component, OnInit } from '@angular/core';
import { ProductCategory } from '../../common/product-category';
import { ProductService } from '../../services/product.service';
import { RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-product-category-menu',
  imports: [RouterModule,CommonModule],
  templateUrl: './product-category-menu.component.html',
  styleUrl: './product-category-menu.component.css'
})
export class ProductCategoryMenuComponent implements OnInit{
  productCategories: ProductCategory[] = [];
  loading = true;
  loadError = false;
  constructor(private productService:ProductService){}
  ngOnInit()  {
      this.listProductCategories();
  }
  listProductCategories() {
    this.loading = true;
    this.loadError = false;
    this.productService.getProductCategories().subscribe({
      next: data => {
        this.productCategories = data;
        this.loading = false;
      },
      error: () => {
        this.loadError = true;
        this.loading = false;
      }
    });
  }
}
