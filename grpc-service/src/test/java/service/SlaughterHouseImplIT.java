package service;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import generated.*;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SlaughterHouseImplIT {

    @Test
    @Disabled("Requires server and DB running locally")
    public void canQueryProductsByAnimal() {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 3004).usePlaintext().build();
        SlaughterHouseGrpc.SlaughterHouseBlockingStub stub = SlaughterHouseGrpc.newBlockingStub(channel);

        AnimalRequest req = AnimalRequest.newBuilder().setAnimalId(1).build();
        ProductListResponse res = stub.getProductsByAnimal(req);
        assertNotNull(res);
        channel.shutdown();
    }

    @Test
    @Disabled("Requires server and DB running locally")
    public void canQueryAnimalsByProduct() {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 3004).usePlaintext().build();
        SlaughterHouseGrpc.SlaughterHouseBlockingStub stub = SlaughterHouseGrpc.newBlockingStub(channel);

        ProductRequest req = ProductRequest.newBuilder().setProductId(1).build();
        AnimalListResponse res = stub.getAnimalsByProduct(req);
        assertNotNull(res);
        channel.shutdown();
    }
}