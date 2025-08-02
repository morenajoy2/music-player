import java.util.List;

import javax.persistence.*;

public class UserPersist {
		private EntityManagerFactory emf;
		private EntityManager em;
		
	public UserPersist() {
		
		emf = Persistence.createEntityManagerFactory("MUSIC PLAYER");
	}
	
	public void createUser(UserEntity user) {
		em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(user);
		em.getTransaction().commit();
		em.close();
	}
	
	public void updateUser(UserEntity user) {
		em = emf.createEntityManager();
		em.getTransaction().begin();
		em.merge(user);
		em.getTransaction().commit();
		em.close();
	}
	
	public void removeUser(UserEntity user) {
		em = emf.createEntityManager();
		em.getTransaction().begin();
		UserEntity userManaged = em.find(UserEntity.class, user.getUid());
		em.remove(userManaged);
		em.getTransaction().commit();
		em.close();
	}
	
	public List<UserEntity> getUsersList(){
		em = emf.createEntityManager();
		Query query = em.createQuery("Select u FROM UserEntity u");
		List<UserEntity> users = query.getResultList();
		em.close();
		return users;
	}
	
	public List<UserEntity> getAllUsers(){
		return null;
	}
	
	public UserEntity getUsername(String username) {
		em= emf.createEntityManager();
		UserEntity user = em.find(UserEntity.class, username);
		em.close();
		return user;
	}
	
	
	public UserEntity getUserByUsernameAndPassword(String username, String password) {
	    em = emf.createEntityManager();
	    Query query = em.createQuery("SELECT u FROM UserEntity u WHERE u.username = :username AND u.password = :password");
	    query.setParameter("username", username);
	    query.setParameter("password", password);
	    List<UserEntity> users = query.getResultList();
	    em.close();

	    if (users.isEmpty()) {
	        return null;
	    } else {
	        return users.get(0); // Return the first matching entity
	    }
	}
	
}
