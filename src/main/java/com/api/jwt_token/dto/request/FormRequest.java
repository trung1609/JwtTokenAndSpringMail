package com.api.jwt_token.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FormRequest {
    String to;
    String subject;
    String content;
    String cc;
    List<MultipartFile> files;
}
