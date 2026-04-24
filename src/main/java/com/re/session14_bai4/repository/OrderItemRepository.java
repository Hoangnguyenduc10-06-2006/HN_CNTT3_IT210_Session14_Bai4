package com.re.session14_bai4.repository;

import com.re.session14_bai4.model.OrderItem;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderItemRepository {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public void save(OrderItem item) {
        getSession().persist(item);
    }

    public List<OrderItem> findByOrderId(Long orderId) {
        return getSession()
                .createQuery("FROM OrderItem oi WHERE oi.order.id = :oid", OrderItem.class)
                .setParameter("oid", orderId)
                .list();
    }
}