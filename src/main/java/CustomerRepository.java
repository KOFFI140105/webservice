
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;



@Stateless
public class CustomerRepository {

    @PersistenceContext(unitName = "storePU")
    private EntityManager em;

    //  Récupère un client par son ID
    public Customer findById(Long id) {
        return em.find(Customer.class, id);
    }

    //  Liste tous les clients
    public List<Customer> findAll() {
        return em.createQuery("SELECT c FROM Customer c", Customer.class)
                 .getResultList();
    }

    //  Crée un nouveau client
    public void create(Customer customer) {
        em.persist(customer);
    }

    // ️ Met à jour un client existant
    public Customer update(Customer customer) {
        return em.merge(customer);
    }

    //  Supprime un client par ID
    public void delete(Long id) {
        Customer customer = findById(id);
        if (customer != null) {
            em.remove(customer);
        }
    }
}
