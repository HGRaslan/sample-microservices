package com.bank.transfer.data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Table(name = "ESB_ROUTE")
@Getter
public class EsbRoute {

    @Id
    private String name;

    private String url;
}
