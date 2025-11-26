package vn.iotstar.Controller.api;

import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*; // Thêm các annotation HTTP
import org.springframework.web.multipart.MultipartFile;
import vn.iotstar.entity.Category;
import vn.iotstar.model.Response;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/category")
public class CategoryAPIController {
    @Autowired
    private ICategoryService categoryService; // 
    @Autowired
    IStorageService storageService; // 

    @GetMapping
    public ResponseEntity<?> getAllCategory() { // 
        return new ResponseEntity<Response>(new Response(true, "Thành công",
            categoryService.findAll()), HttpStatus.OK); // 
    }
    
    // Chi tiết code cho POST, PUT, DELETE đã được cung cấp ở các câu trả lời trước
    // (ví dụ: POST addCategory , PUT updateCategory , DELETE deleteCategory )
    // Bạn cần copy toàn bộ logic đó vào đây.
}