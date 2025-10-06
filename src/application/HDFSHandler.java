package application;

import java.net.URI;

import javax.security.sasl.AuthenticationException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FSDataInputStream;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.LocatedFileStatus;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.RemoteIterator;

public class HDFSHandler {

	private static final String HDFS_URI = "hdfs://localhost:9000";
	private static final String BASE_PATH = "/user_data/";

	public static void registerUser(String userId) throws Exception {
		Configuration config = new Configuration();
		config.set("fs.defaultFS", HDFS_URI);
		FileSystem fs = FileSystem.get(new URI(HDFS_URI), config);

		Path path = new Path(BASE_PATH + userId + ".txt");

		if (fs.exists(path)) {
			FSDataInputStream in = fs.open(path);
			String line = in.readUTF();
			in.close();
			if (ClientInfoModel.fromFile(line).isAlive())
				throw new AuthenticationException();
		}

		FSDataOutputStream out = fs.create(path);
		String newEntry = userId + ",,," + System.currentTimeMillis() + "\n";
		out.writeUTF(newEntry);
		out.close();

	}

	public static StringBuilder updateAliveUser(String userId, String ip, String port) throws Exception {

		System.out.println(userId + "," + ip + "," + port + "," + System.currentTimeMillis());
		Configuration config = new Configuration();
		config.set("fs.defaultFS", HDFS_URI);
		FileSystem fs = FileSystem.get(new URI(HDFS_URI), config);

		Path filePath = new Path(BASE_PATH + userId + ".txt");
		String entry = userId + "," + ip + "," + port + "," + System.currentTimeMillis();

		FSDataOutputStream out = fs.create(filePath, true);
		out.writeUTF(entry);
		out.close();

		StringBuilder userList = new StringBuilder();

		RemoteIterator<LocatedFileStatus> files = fs.listFiles(new Path(BASE_PATH), false);
		while (files.hasNext()) {
			LocatedFileStatus fileStatus = files.next();
			Path path = fileStatus.getPath();
			if (path.getName().equals(userId + ".txt"))
				continue;

			FSDataInputStream in = fs.open(path);
			String line = in.readUTF();
			in.close();

			ClientInfoModel client = ClientInfoModel.fromFile(line);
			if (client.isAlive()) {
				userList.append(client.getName() + ",");
			}
		}

		return userList;
	}

	public static ClientInfoModel getIP(String userId) throws Exception {
		Configuration config = new Configuration();
		config.set("fs.defaultFS", HDFS_URI);
		FileSystem fs = FileSystem.get(new URI(HDFS_URI), config);

		Path filePath = new Path(BASE_PATH + userId + ".txt");

		if (!fs.exists(filePath))
			return null;

		FSDataInputStream in = fs.open(filePath);
		String line = in.readUTF();
		in.close();

		return ClientInfoModel.fromFile(line);
	}
}
