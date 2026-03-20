package br.com.trabalho.mercado.service;

import br.com.trabalho.mercado.exception.ResourceNotFoundException;
import br.com.trabalho.mercado.model.ProductModel;
import br.com.trabalho.mercado.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductModel findById(long id){
        var found = productRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Produto não encontrado!")
        );
        return found;
    }

    public List<ProductModel> findAll(){
        List<ProductModel> products = productRepository.findAll();
        return products;
    }

    public ProductModel create(ProductModel productModel){
        return productRepository.save(productModel);
    }

    public ProductModel update(ProductModel productModel){
        var found = productRepository.findById(productModel.getId()).orElseThrow(
                ()-> new ResourceNotFoundException("Produto não encontrado!")
        );
        found.setName(productModel.getName());
        return productRepository.save(found);
    }

    public void delete(long id){
        var found = productRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Produto não encontrado!")
        );
        productRepository.delete(found);
    }
}
