package com.security.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Builder;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Data
@Entity
@Table(schema = "security", name = "roles")
public class Role {

    @Id
    private Long id;

    @NotNull
    @Pattern(regexp = "^[A-Za-z0-9_]*$")
    @Size(min = 4, max = 20)
    private String name;

    @NotNull
    @ElementCollection(targetClass = Permission.class)
    @CollectionTable(schema = "security", name = "permissions", joinColumns = {@JoinColumn(name = "role_id")})
    @Column(name = "permission_id", updatable = false)
    private Set<Permission> permissions;

}
