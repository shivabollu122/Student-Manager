package exam;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManager {
	
	public static void admin() {
		System.out.println("1.View All Students\n2.Find Student\n3.Update Student\n4.Delete Student\n5.Go back\n6.exit");
	}
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_steps", "root", "root");
		PreparedStatement ps;
		
		
		
		Scanner input = new Scanner(System.in);
		while(true) {
			System.out.println("1.Admin\n2.user\n3.Exit");
			int n = input.nextInt();
			
			switch (n) {
			case 1: {
				System.out.println("1.login\n2.goback");
				int c1 = input.nextInt();
				switch (c1) {
				case 1: {
					admin();
					int n1 = input.nextInt();
					switch (n1) {
					case 1: {
						System.out.println("All Students are:");
						ps=con.prepareStatement("select * from student_manager");
						ResultSet rs = ps.executeQuery();
						while(rs.next()) {
							System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getLong(4) + " " + rs.getString(5) +" "+rs.getString(6) +  " " + rs.getInt(7));
						}
						break;
					}
					case 2:{
						System.out.println("Find Student based on the id:");
						ps=con.prepareStatement("select sname from student_manager where sid=?");
						int id = input.nextInt();
						ps.setInt(1, id);
						ResultSet rs = ps.executeQuery();
						while(rs.next()) {
							System.out.println(rs.getString(1));
						}
						break;
					}
					case 3:{
						System.out.println("select the choice\n1.sname\n2.address\n3.contact\n4.email\n5.password\n6.marks");
						int n2 = input.nextInt();
						switch (n2) {
						case 1: {
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new sname");
							String sname = input.next();
							ps=con.prepareStatement("update student_manager set sname=? where sid = ?");
							ps.setString(1, sname);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						case 2:{
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new Address");
							String saddress = input.next();
							ps=con.prepareStatement("update student_manager set address=? where sid = ?");
							ps.setString(1, saddress);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						case 3:{
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new contact");
							long scontact = input.nextLong();
							ps=con.prepareStatement("update student_manager set contact=? where sid = ?");
							ps.setLong(1, scontact);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						case 4:{
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new email");
							String semail = input.next();
							ps=con.prepareStatement("update student_manager set emaill=? where sid = ?");
							ps.setString(1, semail);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						case 5:{
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new password");
							String spass = input.next();
							ps=con.prepareStatement("update student_manager set password=? where sid = ?");
							ps.setString(1, spass);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						case 6:{
							System.out.println("Enter the sid:");
							int sid = input.nextInt();
							System.out.println("Enter the new marks");
							int smarks = input.nextInt();
							ps=con.prepareStatement("update student_manager set smarks=? where sid = ?");
							ps.setInt(1, smarks);
							ps.setInt(2, sid);
							ps.executeUpdate();
							System.out.println("Successfully updated");
							break;
						}
						default:
							System.out.println("Invalid input");
							break;
						}
						break;
					}
					case 4:{
						System.out.println("Enter the sid:");
						int sidd = input.nextInt();
						ps=con.prepareStatement("delete from student_manager where sid = ?");
						ps.setInt(1, sidd);
						System.out.println("Removed Successfully");
						ps.executeUpdate();
						break;
					}
					case 5:{
						admin();
 						break;
					}
					case 6:{
						System.out.println("Exited Successfully");
						System.exit(0);
						break;
					}
					default:
						System.out.println("Invalid Input");
						break;
					}
					
					break;
				}
				case 2 :{
					break;
				}
				default:
					System.out.println("invalid input");
					break;
				}
				break;
			}
			case 2 :{
				System.out.println("1.CreateAccount\n2.login\n3.exit\n4.goback");
				int c21 = input.nextInt();
				switch (c21) {
				case 1: {
					System.out.println("1.Continue\n2.Goback");
					int c22 = input.nextInt();
					switch (c22) {
					case 1: {
						System.out.println("Enter the sid");
						int sid = input.nextInt();
						System.out.println("Enter the Studentname");
						String name = input.next();
						System.out.println("Enter the Address");
						String address = input.next();
						System.out.println("Enter the Contact:");
						long contact = input.nextLong();
						System.out.println("Enter the email");
						String email = input.next();
						System.out.println("Enter the password");
						String pass = input.next();
						System.out.println("Enter the marks");
						int marks = input.nextInt();
						
						ps=con.prepareStatement("insert into student_manager values(?,?,?,?,?,?,?)");
						ps.setInt(1, sid);
						ps.setString(2, name);
						ps.setString(3, address);
						ps.setLong(4, contact);
						ps.setString(5, email);
						ps.setString(6, pass);
						ps.setInt(7, marks);
						ps.executeUpdate();
						System.out.println("Inserted Successfully");
					}
					case 2:{
						break;
					}
					default:
						System.out.println("Invalid input");
						break;
					}
					break;
				}
				case 2:{
					System.out.println("1.Login\n2.OTP\n3.Goback");
					int n1 = input.nextInt();
					switch (n1) {
					case 1: {
						System.out.println("Enter the sid");
						int sid = input.nextInt();
						System.out.println("Enter the email");
						String email = input.next();
						System.out.println("Enter the password");
						String pass = input.next();
						ps = con.prepareStatement("select email,password from student_manager where sid = ?");
						ps.setInt(1, sid);
						ResultSet rs = ps.executeQuery();
						while(rs.next()) {
							String username=rs.getString(1);
							String password = rs.getString(2);
							
							if(email.equals(username) && password.equals(pass)) {
								System.out.println("1.ViewDetails\n2.Edit\n3.Delete\n4.Exit");
								System.out.println("Enter the Choice:");
								int n3 = input.nextInt();
								switch (n3) {
								case 1: {
									ps = con.prepareStatement("select * from student_manager");
									ResultSet rs1 = ps.executeQuery();
									while(rs1.next()) {
										System.out.println(rs1.getInt(1) + " " + rs1.getString(2) + " " + rs1.getString(3) + " " + rs1.getLong(4) + " " + rs1.getString(5) +" "+rs1.getString(6) +  " " + rs1.getInt(7));
									}
									break;
								}
								case 2:{
									System.out.println("1.sname\n2.address\n3.contact\n4.email\n5.password\n6.marks");
									System.out.println("Select the option");
									int n32 = input.nextInt();
									switch (n32) {
									case 1: {
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new name");
										String name = input.next();
										ps =con.prepareStatement("update student_manager set sname = ? where sid = ?");
										ps.setString(1, name);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully name Updated");
										break;
									}
									case 2:{
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new address");
										String add = input.next();
										ps =con.prepareStatement("update student_manager set address = ? where sid = ?");
										ps.setString(1, add);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully address Updated");
										break;
									}
									case 3:{
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new contact");
										long contact = input.nextLong();
										ps =con.prepareStatement("update student_manager set contact = ? where sid = ?");
										ps.setLong(1, contact);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully Contact Updated");
										break;
									}
									case 4:{
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new email");
										String emailu = input.next();
										ps =con.prepareStatement("update student_manager set email = ? where sid = ?");
										ps.setString(1, emailu);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully email Updated");
										break;
									}
									case 5:{
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new password");
										String passc = input.next();
										ps =con.prepareStatement("update student_manager set password = ? where sid = ?");
										ps.setString(1, passc);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully password Updated");
										break;
									}
									case 6:{
										System.out.println("Enter the sid");
										int id = input.nextInt();
										System.out.println("Enter the new marks");
										int marks = input.nextInt();
										ps =con.prepareStatement("update student_manager set smarks = ? where sid = ?");
										ps.setInt(1, marks);
										ps.setInt(2, id);
										ps.executeUpdate();
										System.out.println("Successfully marks Updated");
										break;
									}
									default:
										System.out.println("Invalid Input");
										break;
									}
									break;
								}
								case 3:{
									System.out.println("Enter the sid");
									int id = input.nextInt();
									ps= con.prepareStatement("delete from student_manager where sid=?");
									ps.setInt(1, id);
									ps.executeUpdate();
									System.out.println("Deleted Successfully");
									break;
								}
								case 4:{
									System.out.println("Exited Successfully");
									System.exit(0);
								}
								default:
									System.out.println("Invalid input");
									break;
								}
								break;
							}else {
								System.out.println("Invalid Email and Password");
								break;
							}
						}
						
						
						
						break;
					}
					case 2:{
						System.out.println("Enter the OTP");
						int otp1 = input.nextInt();
						int otp = 1234;
						if(otp==otp1) {
							System.out.println("Otp vericafation successfull");
							break;
						}else {
							System.out.println("Invalid OTP");
							break;
						}
					}
					case 3:{
						break;
					}
					default:
						System.out.println("Invalid input");
						break;
					}
					break;
				}
				case 3:{
					System.out.println("Exited");
					System.exit(0);
				}
				case 4:{
					break;
				}
				default:
					System.out.println("Invalid input");
					break;
				}
				break;
			}
			case 3:{
				System.out.println("Exited Successfully");
				System.exit(0);
				break;
			}
			default:
				System.out.println("Invald input");
				break;
			}
		}
		
		
		
	}

}
