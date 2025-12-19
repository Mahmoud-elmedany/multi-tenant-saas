package org.example.multitenantsaas.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import java.time.LocalDateTime;
@Entity
public class tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @ManyToOne
    private Users assigned;
    @ManyToOne

    private projects projects;
    @ManyToOne

    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;
    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Users getAssigned() {
        return assigned;
    }

    public void setAssigned(Users assigned) {
        this.assigned = assigned;
    }

    public projects getProjects() {
        return projects;
    }

    public void setProjects(projects projects) {
        this.projects = projects;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


}
