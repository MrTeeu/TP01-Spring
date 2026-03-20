package br.com.trabalho.mercado.service;

import br.com.trabalho.mercado.dto.CategoryDto;
import br.com.trabalho.mercado.exception.ResourceNotFoundException;
import br.com.trabalho.mercado.mapper.CustomModelMapper;
import br.com.trabalho.mercado.model.CategoryModel;
import br.com.trabalho.mercado.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryDto findById(long id){
        var found = categoryRepository.findById(id).orElseThrow(() -> new
                ResourceNotFoundException("Category nao encontrada"));
        return CustomModelMapper.parseObject(found, CategoryDto.class);
    }

    public List<CategoryDto> findAll(){
        var categorys = categoryRepository.findAll();
        return CustomModelMapper.parseObjectList(categorys, CategoryDto.class);
    }

    public CategoryDto create(CategoryDto categoryDto){
        CategoryModel categoryModel = CustomModelMapper.parseObject(categoryDto, CategoryModel.class);
        return CustomModelMapper.parseObject(categoryRepository.save(categoryModel), CategoryDto.class);
    }

    public CategoryDto update(CategoryDto categoryDto){
        var found = categoryRepository.findById(categoryDto.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Category não encontrado")
        );
        found.setName(categoryDto.getName());
        return CustomModelMapper.parseObject(categoryRepository.save(found), CategoryDto.class);
    }
    public void delete(long id){
        CategoryModel found = categoryRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Category não encontrada!")
        );
        categoryRepository.delete(found);
    }
}
