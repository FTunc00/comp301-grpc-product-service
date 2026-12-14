package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

/** TODO: Create and start the gRPC server on port 9090. */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        ProductRepository repository=new ProductRepository();
        ProductServiceImpl productService=new ProductServiceImpl(repository);

        Server server= ServerBuilder.forPort(PORT).addService(productService).build().start();
        System.out.println("Product gRPC Server started on port " + PORT);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down Product gRPC Server...");
            server.shutdown();
        }));

        // 5. Keep the server running
        server.awaitTermination();
    }


        // TODO: Create ProductRepository and ProductServiceImpl.
        // TODO: Build the server, register the service and start it.
        // TODO: Keep the server running and add a shutdown hook.

}

