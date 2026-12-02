package com.logistream.backend.driver;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDriverRequest (
    @NotNull @Size(max = 200) String name,
    @NotNull @Size(max = 20) String phone
){}
