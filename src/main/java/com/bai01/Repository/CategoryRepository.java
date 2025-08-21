package com.bai01.Repository;

import com.bai01.Model.Entity.Category;

import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class CategoryRepository {
    //Tiêm bean entityManager --> thao tác với các đối tượng java
    @PersistenceContext
    private EntityManager em;

    public List<Category> findAll() {
        return em.createQuery("from Category", Category.class).getResultList();
    }

    public Category findById(int categoryId) {
        return em.createQuery("from Category where categoryId = :categoryId", Category.class).setParameter("categoryId", categoryId).getSingleResult();
    }

    /*
     * LƯU Ý QUAN TRỌNG:
     * Khi thay đổi dữ liệu thì phải quản lý transaction: commit khi thành công, rollback khi thất bại
     * Sử dụng @Transactionl của Spring Framework để quản lý transaction
     * */
    @Transactional
    public boolean save(Category category) {
        try{
            em.persist(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    public boolean update(Category category){
        try{
            em.merge(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    public boolean delele(int categoryId){
        try{
            Category category = findById(categoryId);
            em.remove(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
