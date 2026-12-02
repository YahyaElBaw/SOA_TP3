package isetjb.soa.tpmicro.productservice;

import java.util.stream.Stream;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
class DummyDataCLR implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DummyDataCLR(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... strings) throws Exception {
        Stream.of("Pencil", "Book", "Eraser").forEach(s -> productRepository.save(new Product(s)));
        System.out.println("== Produits initialisés dans H2 ==");
        productRepository.findAll().forEach(s -> System.out.println("-> ID: " + s.getId() + " | Name: " + s.getName()));
    }
}
