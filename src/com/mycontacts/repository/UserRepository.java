package com.mycontacts.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import com.mycontacts.helper.UserList;
import com.mycontacts.user.UserProfile;

import java.nio.file.*;


public class UserRepository {
	private static final Path rootDir = Path.of("data");
	private static final Path usersFile = rootDir.resolve("users.txt");

	public static void usersFileToMap() throws IOException {
		if(!Files.exists(rootDir)) Files.createDirectories(rootDir);
		if(!Files.exists(usersFile)) {
			Files.createFile(usersFile);

			try (BufferedWriter w = Files.newBufferedWriter(usersFile, StandardCharsets.UTF_8)) {
				w.write("# userId  #  email  #  name  #  phone  #  passwordHash  #  accType");
				w.newLine();
			}
			catch (Exception e){
				System.out.println(e.getMessage());
			}

			return;
		}

		try (BufferedReader r = Files.newBufferedReader(usersFile, StandardCharsets.UTF_8)) {
			String line;
			while ((line = r.readLine()) != null) {
				if (line.isBlank() || line.startsWith("#")) continue;
				
				String[] p = line.split("  #  ");
				if (p.length < 6) continue;
				UserProfile userProfile =  UserProfile.builder().name(p[2]).userId(p[0]).email(p[1]).phone(p[3]).passwordHash(p[4]).accType(p[5]).build();
				UserList.addUser(p[1],userProfile);
//				System.out.println(UserList.getHashMapContents().get(p[1]));
			}
		}
		catch (Exception e){
			System.out.println(e.getMessage());
		}


	}

	public static void appendToUsersFile(UserProfile userProfile) throws IOException{
		String line = String.join("  #  ", 
				userProfile.getUserId(), 
				userProfile.getEmail(), 
				userProfile.getName(), 
				userProfile.getPhone(), 
				userProfile.getPasswordHash(), 
				userProfile.getAccType());


		try (BufferedWriter w = Files.newBufferedWriter(usersFile, StandardCharsets.UTF_8,
				StandardOpenOption.APPEND)) {
			w.write(line);
			w.newLine();
		}catch (Exception e){
			System.out.println(e.getMessage());
		}

	}

	public static void rewriteUsersFile() throws IOException {
		Path tmp = Files.createTempFile(usersFile.getParent(), "users-", ".tmp");
		try (BufferedWriter w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
			w.write("# userId  #  email  #  name  #  phone  #  passwordHash  #  accType");
			w.newLine();
			for (String email: UserList.getHashMapContents().keySet()) {
				UserProfile userprofile = UserList.getHashMapContents().get(email);
				if (userprofile == null) continue;
				String line = String.join("  #  ", 
						userprofile.getUserId(), 
						userprofile.getEmail(), 
						userprofile.getName(), 
						userprofile.getPhone(), 
						userprofile.getPasswordHash(), 
						userprofile.getAccType());

				w.write(line);
				w.newLine();
			}
		}catch (Exception e){
			System.out.println(e.getMessage());
		}
		Files.move(tmp, usersFile,
				StandardCopyOption.REPLACE_EXISTING,
				StandardCopyOption.ATOMIC_MOVE);

	}
}



