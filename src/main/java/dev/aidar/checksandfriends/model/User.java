package dev.aidar.checksandfriends.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Objects;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "app_users")
public class User {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "tg_id", nullable = false, unique = true)
    private long tgId;

    private String username;
    private String phone;
    private String bankDetails;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Receipt> receipts;

}
