

export interface Product {
    id:string;
    sku:string;
    name:string;
    description:string;
    price:number;
    active:boolean;
    createdAt: string;
}

export interface ProductCreateRequest {
    sku:String;
    name: String;
    description: String;
    price: number;
}