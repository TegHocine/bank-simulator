package org.example.banksimulator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.banksimulator.enums.TransactionType;

import java.math.BigDecimal;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "transactions")
@EqualsAndHashCode(callSuper = true)
public class Transaction extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne()
    @JoinColumn(name = "account_id")
    private Account account;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private String description;
}