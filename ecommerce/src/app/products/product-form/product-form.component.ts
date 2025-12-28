import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, ActivatedRoute, RouterModule } from '@angular/router';
import { Product } from '../../models/product.model';
import { Category } from '../../models/category.model';
import { ProductService } from '../../services/product.service';
import { CategoryService } from '../../services/category.service';

@Component({
    selector: 'app-product-form',
    standalone: true,
    imports: [CommonModule, FormsModule, RouterModule],
    templateUrl: './product-form.component.html',
    styleUrl: './product-form.component.css'
})
export class ProductFormComponent implements OnInit {
    product: Product = { name: '', price: 0, stock: 0 };
    categories: Category[] = [];
    selectedCategoryId?: number;
    isEditMode = false;
    productId?: number;

    constructor(
        private productService: ProductService,
        private categoryService: CategoryService,
        private router: Router,
        private route: ActivatedRoute
    ) { }

    ngOnInit(): void {
        this.loadCategories();

        const id = this.route.snapshot.paramMap.get('id');
        if (id) {
            this.isEditMode = true;
            this.productId = +id;
            this.loadProduct();
        }
    }

    loadCategories(): void {
        this.categoryService.list().subscribe({
            next: (data) => this.categories = data,
            error: (err) => console.error('Error loading categories', err)
        });
    }

    loadProduct(): void {
        if (this.productId) {
            this.productService.get(this.productId).subscribe({
                next: (data) => {
                    this.product = data;
                    this.selectedCategoryId = data.category?.id;
                },
                error: (err) => console.error('Error loading product', err)
            });
        }
    }

    onSubmit(): void {
        // Set the selected category
        if (this.selectedCategoryId) {
            this.product.category = { id: this.selectedCategoryId, name: '' };
        }

        if (this.isEditMode && this.productId) {
            this.productService.update(this.productId, this.product).subscribe({
                next: () => this.router.navigate(['/products']),
                error: (err) => console.error('Error updating product', err)
            });
        } else {
            this.productService.create(this.product).subscribe({
                next: () => this.router.navigate(['/products']),
                error: (err) => console.error('Error creating product', err)
            });
        }
    }
}
