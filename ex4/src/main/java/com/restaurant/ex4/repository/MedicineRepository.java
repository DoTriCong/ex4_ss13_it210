package com.restaurant.ex4.repository;

import com.restaurant.ex4.entity.Medicine;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    private final EntityManager entityManager;

    public MedicineRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        Session session = entityManager.unwrap(Session.class);
        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        return session.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}
