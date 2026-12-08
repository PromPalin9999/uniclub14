package com.example.uniclub14.service.imp;

import com.example.uniclub14.service.FileServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;


@Service
public class FileServicesImp implements FileServices {


    @Value("${file.path}")
    private String uploadPath;


    @Override
    public void saveFile(MultipartFile file) {

        Path pathUpload = Paths.get(uploadPath);

        if (!Files.exists(pathUpload)) {
            try {
                Files.createDirectories(pathUpload);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }

        try {
            Files.copy(file.getInputStream(), pathUpload.resolve(file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }


}
