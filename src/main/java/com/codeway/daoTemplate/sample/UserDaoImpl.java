package com.codeway.daoTemplate.sample;

import com.codeway.daoTemplate.dao.GenericDaoImpl;
//import com.codeway.daoTemplate.utils.TemplateLogger;
//import com.codeway.daoTemplate.utils.PooledDataSource;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());

//		super(User.class, PooledDataSource.getInstance());
//		TemplateLogger.shouldLog =false;
	}
	
	public User getUserByMobileNo(String mobile) throws Exception {
		 return getSingleEntity("mobile=?", mobile);
	}

//	public List<User> searchUsersByName(String name) throws Exception {
//		return getList("name like ?", "%"+name+"%");
//	}
//	private static UserDaoImpl instance;
//	
//	public static UserDaoImpl getInstance() {
//		if(instance ==null){
//			synchronized (UserDaoImpl.class) {
//	            if(instance == null){
//	                instance = new UserDaoImpl();
//	            }
//	        }
//		}
//		return instance;
//	}
	
	public static void main(String[] args) throws Exception{

		UserDaoImpl userDao = new UserDaoImpl();

		// CREATE
		User user = new User();
		user.setEmail("test@abc1.com");
		user.setName("user 2 ");
		user.setMobile("999999998");

		userDao.save(user);
		System.out.println("[CREATE] data tersimpan, id = " + user.getId());

		// READ
		User existing = userDao.getUserByMobileNo("999999998");
		System.out.println("[READ] nama = " + existing.getName());

		// UPDATE
		existing.setName("user 2 (sudah diupdate)");
		userDao.update(existing);

		User afterUpdate = userDao.get(existing.getId());   // ambil ulang dari database
		System.out.println("[UPDATE] nama setelah update = " + afterUpdate.getName());

		// DELETE
		userDao.remove(existing.getId());

		User afterDelete = userDao.get(existing.getId());   // seharusnya sudah null
		if (afterDelete == null) {
			System.out.println("[DELETE] data dengan id " + existing.getId() + " berhasil dihapus");
		} else {
			System.out.println("[DELETE] data masih ada, penghapusan gagal");
		}
	}
}