import { inject, Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Product, ProductCreateRequest } from './product.model';

@Service()
export class ProductApi {

    private http = inject(HttpClient);

    private url = 'http://localhost:8080/api/v1/products';
    getProducts() {
        return this.http.get<Product[]>(`${this.url}/get`);
    }
    createProducts(request : ProductCreateRequest) {
        return this.http.post<Product>(`${this.url}/create`, request);
    }
}
