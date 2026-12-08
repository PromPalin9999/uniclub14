package com.example.uniclub14.service.imp;

import com.example.uniclub14.entity.*;
import com.example.uniclub14.repository.ProductRepository;
import com.example.uniclub14.repository.VariantRepository;
import com.example.uniclub14.request.InsertProductRequest;
import com.example.uniclub14.service.FileServices;
import com.example.uniclub14.service.ProductServices;
import com.example.uniclub14.utils.CheckSumUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceImp implements ProductServices {

    @Autowired
    private FileServices fileServices;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private VariantRepository variantRepository;


    @Transactional
    @Override
    public void insertProduct(InsertProductRequest productRequest) {

        String checkSum = CheckSumUtils.calculateSHA256(productRequest.file());

        System.out.println("Checksum server : " + checkSum + " - checkSum FE : " + productRequest.checkSum());

        if (checkSum.equals(productRequest.checkSum())) {
            fileServices.saveFile(productRequest.file());
            ProductEntity product = new ProductEntity();
            product.setName(productRequest.productName());
            product.setDescription(productRequest.description());
            product.setPrice(productRequest.price());


            BrandEntity brandEntity = new BrandEntity();
            brandEntity.setId(productRequest.idBranch());

            product.setBrand(brandEntity);

            productRepository.save(product);


            VariantEntity variant = new VariantEntity();
            variant.setProduct(product);

            variant.setImages(productRequest.file().getOriginalFilename());

            SizeEntity size = new SizeEntity();
            size.setId(productRequest.idSize());

            ColorEntity color = new ColorEntity();
            color.setId(productRequest.idColor());

            variant.setSize(size);
            variant.setColor(color);
            variant.setPrice(productRequest.price());
            variant.setQuantity(productRequest.quantity());

            variantRepository.save(variant);


        }


    }
}
