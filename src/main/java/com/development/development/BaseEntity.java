package com.development.development;

import java.util.Date;

public abstract class BaseEntity {

    private Long id;
    private Date creationDate;
    private Date updateDate;

    public Long getId() {
        return id;
    }

}

