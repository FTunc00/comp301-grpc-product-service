
package com.example.product.server;

import com.example.product.repository.ProductRepository;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;

public class ProductServiceImpl extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }


    // 1. GetProduct: Find a product by ID
    @Override
    public void getProduct(

            ProductRequest request,
            StreamObserver<Product> responseObserver) {

        var result = repository.findById(request.getProductId());

        if (result.isEmpty()) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription("Product not found")
                            .asRuntimeException()
            );
            return;
        }

        responseObserver.onNext(result.get());
        responseObserver.onCompleted();
    }

    // 2. GetAvailableProducts: Return all available products
    @Override
    public void getAvailableProducts(
            ProductListRequest request,
            StreamObserver<ProductListResponse> responseObserver) {

        ProductListResponse response = ProductListResponse.newBuilder()
                .addAllProducts(repository.findAvailable())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // 3. StreamProducts: Send available products individually
    @Override
    public void streamProducts(
            ProductListRequest request,
            StreamObserver<Product> responseObserver) {

        for (Product product : repository.findAvailable()) {
            responseObserver.onNext(product);
        }

        responseObserver.onCompleted();
    }
}
