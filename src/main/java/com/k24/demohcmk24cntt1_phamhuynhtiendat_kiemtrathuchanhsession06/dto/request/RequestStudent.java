package com.k24.demohcmk24cntt1_phamhuynhtiendat_kiemtrathuchanhsession06.dto.request;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class RequestStudent {
    private Long id;
    private String fullName;
    private String email;
    private double gpa;
}
