package isetjb.soa.tpmicro.productservice;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductRestService {

    private final ProductRepository productRepository;

    public ProductRestService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Value("${server.port:8080}")
    private String port;

    @Value("${vglobale:xxxxx}")
    private String globale;

    @Value("${sujet:tp.microservice@isetjb.rnu.tn}")
    private String sujet;

    @RequestMapping("/messages")
    public String tellMe() {
        return "c'est l'instance du " + port + " qui a répondu ! : sujet = " + sujet + " : globale = " + globale;
    }

    @RequestMapping("/produits")
    public Iterable<Product> getProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/produits/{id}")
    public Product getProductById(@PathVariable int id) {
        Optional<Product> p = productRepository.findById(id);
        return p.orElse(null);
    }

    @PostMapping("/produits")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @PutMapping("/produits/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        Optional<Product> opt = productRepository.findById(id);
        if (opt.isPresent()) {
            Product current = opt.get();
            current.setName(product.getName());
            return productRepository.save(current);
        }
        return null;
    }

    @DeleteMapping("/produits/{id}")
    public void deleteProduct(@PathVariable int id) {
        productRepository.deleteById(id);
    }
}
