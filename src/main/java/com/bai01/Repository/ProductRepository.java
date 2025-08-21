package com.bai01.Repository;

import com.bai01.Model.Entity.Product;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class ProductRepository implements ProductImp{

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Product> getProducts() {
        return em.createQuery("from Product",Product.class).getResultList();
    }

    @Transactional
    @Override
    public boolean addProduct(Product product) {
        try{
            em.persist(product);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean updateProduct(Product product) {
        try{
            em.merge(product);
            return true;
        } catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean deleteProduct(long id) {
        try {
            Product product = findProductById(id);
            em.remove(product);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Product findProductById(long id) {
        return em.createQuery("from Product where productId = :id",Product.class)
                .setParameter("id",id).getSingleResult();
    }

    @Override
    public List<Product> filterProducts(Long categoryId, String searchName, String sortOrder) {
        StringBuilder hql = new StringBuilder("from Product p where 1=1");

        // Lọc theo category
        if (categoryId != null) {
            hql.append(" and p.categoryId = :categoryId");
        }

        // Lọc theo tên sản phẩm (search)
        if (searchName != null && !searchName.isEmpty()) {
            hql.append(" and p.productName like :searchName");
        }

        // Sắp xếp
        if ("desc".equalsIgnoreCase(sortOrder)) {
            hql.append(" order by p.price desc");
        } else {
            hql.append(" order by p.price asc"); // mặc định asc
        }

        TypedQuery<Product> query = em.createQuery(hql.toString(), Product.class);

        // set parameter
        if (categoryId != null) {
            query.setParameter("categoryId", categoryId);
        }
        if (searchName != null && !searchName.isEmpty()) {
            query.setParameter("searchName", "%" + searchName + "%");
        }

        return query.getResultList();
    }
}
