
package com.example.product.client;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        // 1. Create ManagedChannel
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {

            // 2. Create blocking stub
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // 3. GetProduct: Retrieve three existing products
            System.out.println("----- GET PRODUCT -----");

            int[] productIds = {1, 2, 3};

            for (int id : productIds) {

                Product product = stub.getProduct(
                        ProductRequest.newBuilder()
                                .setProductId(id)
                                .build()
                );

                printProduct(product);
            }

            // 4. GetAvailableProducts
            System.out.println("\n----- AVAILABLE PRODUCTS -----");

            ProductListResponse response = stub.getAvailableProducts(
                    ProductListRequest.getDefaultInstance()
            );

            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            // 5. Test NOT_FOUND
            System.out.println("\n----- NOT FOUND TEST -----");

            try {

                stub.getProduct(
                        ProductRequest.newBuilder()
                                .setProductId(999)
                                .build()
                );

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("NOT_FOUND error handled successfully.");
                } else {
                    throw e;
                }
            }

            // 6. Test two-second deadline
            System.out.println("\n----- DEADLINE TEST -----");

            try {

                ProductServiceGrpc.ProductServiceBlockingStub deadlineStub =
                        stub.withDeadlineAfter(2, TimeUnit.SECONDS);

                Product product = deadlineStub.getProduct(
                        ProductRequest.newBuilder()
                                .setProductId(7)
                                .build()
                );

                System.out.println("Request completed before deadline.");
                printProduct(product);

            } catch (StatusRuntimeException e) {

                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("DEADLINE_EXCEEDED error handled successfully.");
                } else {
                    throw e;
                }
            }

            // 7. StreamProducts: Receive products individually
            System.out.println("\n----- STREAM PRODUCTS -----");

            Iterator<Product> productStream = stub.streamProducts(
                    ProductListRequest.getDefaultInstance()
            );

            while (productStream.hasNext()) {

                Product product = productStream.next();

                System.out.println("Received product:");
                printProduct(product);
            }

        } finally {

            // 8. Gracefully close the channel
            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }

            System.out.println("\nClient channel closed.");
        }
    }

    // Helper method to display product details
    private static void printProduct(Product product) {

        System.out.println("--------------------");
        System.out.println("ID: " + product.getProductId());
        System.out.println("Name: " + product.getName());
        System.out.println("Description: " + product.getDescription());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Available: " + product.getAvailable());
        System.out.println("Category: " + product.getCategory());
    }
}
