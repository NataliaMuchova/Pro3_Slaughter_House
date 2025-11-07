package service;

import database.AnimalDAO;
import database.AnimalEntity;
import database.ProductDAO;
import database.ProductEntity;
import generated.*;
import io.grpc.stub.StreamObserver;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SlaughterHouseImpl extends SlaughterHouseGrpc.SlaughterHouseImplBase
{
    private final ProductDAO productDAO;
    private final AnimalDAO animalDAO;

    public SlaughterHouseImpl() {
        this.productDAO = new ProductEntity();
        this.animalDAO = new AnimalEntity();
    }

    @Override
    public void getAnimalsByProduct(ProductRequest request, StreamObserver<AnimalListResponse> responseObserver) {
        try {
            int productId = request.getProductId();
            ArrayList<Integer> animalIds = productDAO.readAnimalsInProduct(productId);
            if (animalIds == null) animalIds = new ArrayList<>();

            AnimalListResponse.Builder resp = AnimalListResponse.newBuilder();
            Set<Integer> seen = new HashSet<>();
            for (Integer id : animalIds) {
                if (id == null || seen.contains(id)) continue;
                seen.add(id);
                Animal.Builder a = Animal.newBuilder();
                a.setRegistrationNumber(String.valueOf(id));
                resp.addAnimals(a.build());
            }
            responseObserver.onNext(resp.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void getProductsByAnimal(AnimalRequest request, StreamObserver<ProductListResponse> responseObserver) {
        try {
            int animalId = request.getAnimalId();
            ArrayList<Integer> productIds = animalDAO.readProductsWithAnimal(animalId);
            if (productIds == null) productIds = new ArrayList<>();

            ProductListResponse.Builder resp = ProductListResponse.newBuilder();
            Set<Integer> seen = new HashSet<>();
            for (Integer id : productIds) {
                if (id == null || seen.contains(id)) continue;
                seen.add(id);
                Product.Builder p = Product.newBuilder();
                p.setProductId(id);
                resp.addProducts(p.build());
            }
            responseObserver.onNext(resp.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}