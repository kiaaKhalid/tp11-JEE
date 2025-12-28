import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Product } from '../../models/product.model';
import { ProductService } from '../../services/product.service';

@Component({
    selector: 'app-product-list',
    standalone: true,
    imports: [CommonModule, RouterModule],
    templateUrl: './product-list.component.html',
    styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {
    products: Product[] = [];

    constructor(private productService: ProductService) { }

    ngOnInit(): void {
        this.loadProducts();
    }

    loadProducts(): void {
        this.productService.list().subscribe({
            next: (data) => this.products = data,
            error: (err) => console.error('Error loading products', err)
        });
    }

    deleteProduct(id: number): void {
        if (confirm('Êtes-vous sûr de vouloir supprimer ce produit ?')) {
            this.productService.delete(id).subscribe({
                next: () => this.loadProducts(),
                error: (err) => console.error('Error deleting product', err)
            });
        }
    }
}
