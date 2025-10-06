package application;

import java.io.IOException; 
public class ApiMethod {

	public static String handleRegisterRequest(String userName) throws IOException {
		String msg;
		try {
			HDFSHandler.registerUser(userName);
			msg = "Successfull register";

		} catch (Exception e) {
			System.out.println(e.getMessage());
			msg = "Error: user is already exist";
		}
		return msg;
	}

	public static StringBuilder handleLiveMsg(String name, String ip, String port) throws IOException {
		try {
			StringBuilder userList = HDFSHandler.updateAliveUser(name, ip, port);
			return userList;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return new StringBuilder("Error: you are not register");
		}

	}

	public static String handleUserTalkRequest(String name ) throws IOException {
		 
		ClientInfoModel clientInfoModel;
		try {
			clientInfoModel = HDFSHandler.getIP(name);
			if (clientInfoModel != null) {
				if (clientInfoModel.isAlive()) {
					String userInfo = clientInfoModel.getName() + "," + clientInfoModel.getIp() + ","
							+ clientInfoModel.getPort();
					return (userInfo);
				} else {
					return("Error: user offline");
				}
			} else {
				return("Error: user not found");
			}
		} catch (Exception e) {

			System.out.println(e.getMessage());
			return("Error: server error");
		}

	}
}
