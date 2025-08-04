package com.galerie.ecom.payload;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class APIResponse {
    private String message;
    private boolean status;

    public APIResponse(String message, boolean status) {  // Manually added constructor
        this.message = message;
        this.status = status;
    }
}
