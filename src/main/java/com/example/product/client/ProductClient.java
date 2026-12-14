package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        // TODO: Create ManagedChannel.
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            // TODO: Create generated blocking/asynchronous stub(s).
            ProductServiceGrpc.ProductServiceBlockingStub stub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // TODO: Test GetProduct and GetAvailableProducts.
            System.out.println("\n--- GetProduct ---");

            for (int id : new int[]{1, 2, 3}) {
                ProductRequest request = ProductRequest.newBuilder()
                        .setProductId(id)
                        .build();

                Product product = stub.getProduct(request);
                printProduct(product);
            }

            System.out.println("\n--- GetAvailableProducts ---");

            ProductListResponse response = stub.getAvailableProducts(
                    ProductListRequest.newBuilder().build()
            );

            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            // TODO: Test NOT_FOUND and withDeadlineAfter(2, TimeUnit.SECONDS).
            System.out.println("\n--- NOT_FOUND Test ---");

            try {
                stub.getProduct(ProductRequest.newBuilder()
                        .setProductId(999)
                        .build());
            } catch (StatusRuntimeException e) {
                System.out.println("Error: " + e.getStatus().getCode());
            }

            System.out.println("\n--- Deadline Test ---");

            try {
                Product product = stub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder()
                                .setProductId(1)
                                .build());

                printProduct(product);

            } catch (StatusRuntimeException e) {
                System.out.println("Deadline status: "
                        + e.getStatus().getCode());
            }

            // TODO: Consume StreamProducts and display products as they arrive.
            System.out.println("\n--- StreamProducts ---");

            Iterator<Product> products = stub.streamProducts(
                    ProductListRequest.newBuilder().build()
            );

            while (products.hasNext()) {
                printProduct(products.next());
            }

            System.out.println("\n--- Serialization Test ---");

            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = request.toByteArray();

            System.out.print("Serialized bytes: ");

            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }

            System.out.println();

            ProductRequest decodedRequest = ProductRequest.parseFrom(data);

            System.out.println("Decoded ID: " + decodedRequest.getProductId());

        } finally {
            // TODO: Shut down the channel in a finally block.
            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }
        }
    }

    private static void printProduct(Product product) {
        System.out.println(
                "ID: " + product.getProductId()
                        + " | Name: " + product.getName()
                        + " | Description: " + product.getDescription()
                        + " | Price: " + product.getPrice()
                        + " | Available: " + product.getAvailable()
                        + " | Category: " + product.getCategory()
                        + " | Rating: " + product.getRating()
        );
    }
}