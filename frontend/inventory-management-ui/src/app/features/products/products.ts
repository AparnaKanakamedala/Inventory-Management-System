import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { ProductApi } from './product-api';
import { Product, ProductCreateRequest } from './product.model';

@Component({
  imports: [ ReactiveFormsModule],
  selector: 'app-products',
  styleUrl: './products.scss',
  templateUrl: './products.html',
})
export class Products implements OnInit{

  private productApi = inject(ProductApi);
  private cdr = inject(ChangeDetectorRef)
  private formBuilder = inject(FormBuilder);
  // products = [
  //   // {name: 'Product 1', sku: '001', description: 'Description of Product 1', price: 10.99, status: 'In stock'},
  //   // {name: 'Product 2', sku: '002', description: 'Description of Product 2', price: 15.49, status: 'Out of stock'},
  //   // {name: 'Product 3', sku: '003', description: 'Description of Product 3', price: 7.99, status: 'In stock'},
  //   // {name: 'Product 4', sku: '004', description: 'Description of Product 4', price: 12.99, status: 'In stock'},
  //   // {name: 'Product 5', sku: '005', description: 'Description of Product 5', price: 9.49, status: 'Out of stock'},
  //   // {name: 'Product 6', sku: '006', description: 'Description of Product 6', price: 14.99, status: 'In stock'},
  //   // {name: 'Product 7', sku: '007', description: 'Description of Product 7', price: 11.49, status: 'In stock'},
  //   // {name: 'Product 8', sku: '008', description: 'Description of Product 8', price: 8.99, status: 'Out of stock'},
  //   // {name: 'Product 9', sku: '009', description: 'Description of Product 9', price: 13.49, status: 'In stock'},
  //   // {name: 'Product 10', sku: '010', description: 'Description of Product 10', price: 6.99, status: 'In stock'}
  // ];
  products:Product[] = [];
  showAddForm = false;

  productForm = this.formBuilder.group({
    sku : ['', Validators.required],
    name : ['', Validators.required],
    description : [''],
    price : ['', [Validators.required, Validators.min(0.01)]]
  });

  ngOnInit(): void {
      this.productApi.getProducts().subscribe(
        {
          next: (data) => {this.products = data;
            console.log("data received:", data);
            this.cdr.markForCheck();
          },
          error: (error) => {console.error('Error Fetching Products:', error);}
        }
      );
  }

  createProduct(): void {
    if (this.productForm.invalid) {
      this.productForm.markAllAsTouched();
      return;
    }

    const formValue = this.productForm.getRawValue();

    const request: ProductCreateRequest = {
      sku: formValue.sku!,
      name: formValue.name!,
      description: formValue.description ?? '',
      price: Number(formValue.price)
    };

    this.productApi.createProducts(request).subscribe({
      next: (createdProduct) => {
        console.log('Product created:', createdProduct);

        // Refresh the product list from the backend
        this.productApi.getProducts().subscribe({
          next: (data) => {
            this.products = data;
            this.cdr.markForCheck();
          },
          error: (error) => {
            console.error('Error refreshing products:', error);
          }
        });

        this.productForm.reset({
          sku: '',
          name: '',
          description: '',
          price: ''
        });

        this.showAddForm = false;
        this.cdr.markForCheck();

        alert('Product created successfully!');
      },
      error: (error) => {
        console.error('Error creating product:', error);
        alert(error.error?.message || 'Failed to create product.');
      }
    });
  }
}
