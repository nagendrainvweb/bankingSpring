package com.avtechky.banking.data;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class AccountDto {
    private Long id;
    private String accountHolderName;
    private String amount;
}
