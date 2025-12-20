package com.avtechky.banking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "login_logs",
indexes = {
        @Index(name = "idx_login_logs_user_id", columnList = "user_id")
})
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class LoginLogEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "user_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_login_logs_user")
    )
    private User user;
    private String username;
    private String accessToken;
    private String refreshToken;

}
