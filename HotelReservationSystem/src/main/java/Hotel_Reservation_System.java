import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Hotel_Reservation_System {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
//            System.out.println("Driver loaded successfully!");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_db",
                    "root",
                    "root"
            );
//            System.out.println("Connection established!");

            Scanner scan = new Scanner(System.in);

            while (true) {
                System.out.println();
                System.out.println("HOTEL MANAGEMENT SYSTEM");
                System.out.println("1. Reserve a room");
                System.out.println("2. View Reservation");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. EXIT");
                System.out.print("Choose an option: ");
                int choice = scan.nextInt();

                switch (choice) {
                    case 1:
                        reserveRoom(con, scan);
                        break;
                    case 2:
                    	viewReservations(con);
                        break;
                    case 3:
                        getRoomNumber(con, scan);
                        break;
                    case 4:
                        updateReservation(con, scan);
                        break;
                    case 5:
                        deleteReservation(con, scan);
                        break;
                    case 0:
                        exit();
                        scan.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static void reserveRoom(Connection con, Scanner scan) {
        try {
            System.out.print("Enter guest name: ");
            String guestName = scan.next();
            System.out.print("Enter room number: ");
            int roomNumber = scan.nextInt();
            System.out.print("Enter contact number: ");
            String contactNumber = scan.next();

            String sql = "INSERT INTO reservations (guest_name, room_number, contact_number) VALUES ('"
                    + guestName + "', " + roomNumber + ", '" + contactNumber + "')";

            try (Statement stmt = con.createStatement()) {
                int affectedRows = stmt.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation successful!");
                } else {
                    System.out.println("Reservation failed.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void viewReservations(Connection con) throws SQLException {
    	String sql="SELECT reservation_id, guest_name , room_number, contact_number, reservation_date FRom reservations";
    	try (Statement stmt=con.createStatement();
    			ResultSet result=stmt.executeQuery(sql)){
    		
    		System.out.println("Current Reservation");
    		System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");
            System.out.println("| Reservation ID | Guest           | Room Number   | Contact Number      | Reservation Date        |");
            System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");
             
    		while(result.next()) {
    			int reservationId=result.getInt("reservation_id");
    			String guestName=result.getString("guest_name");
    			int roomNumber=result.getInt("room_number");
    			String contactNumber=result.getString("contact_number");
    			String reservationDate=result.getString("reservation_date");
    			
    			 System.out.printf("| %-14d | %-15s | %-13d | %-20s | %-19s   |\n",
                         reservationId, guestName, roomNumber, contactNumber, reservationDate);
    			 
    			 System.out.println("+----------------+-----------------+---------------+----------------------+-------------------------+");	     			
    		}
			
		} 
    }

    private static void getRoomNumber(Connection con, Scanner scan) {
        try {
        	System.out.println("Enter reservation ID");
        	int reservationId=scan.nextInt();
        	System.out.println("Enter guest name");
        	String guestName=scan.next();
        	
        	String sql = "SELECT room_number FROM reservations WHERE reservation_id = " 
                    + reservationId + " AND guest_name = '" + guestName + "'";

        	
        	try(Statement stmt=con.createStatement();
        			ResultSet result=stmt.executeQuery(sql)) {
        		if(result.next()) {
        			int roomNumber=result.getInt("room_number");
        			System.out.println("Room number for Reservation ID" + reservationId+" and Guest" +guestName+"is:"+roomNumber);;
        		}
        		else {
        			System.out.println("Reservation not found for the given ID and guest name.");
        		}
        	}		
		} catch (Exception e) {
			e.printStackTrace();
		}
    }

    private static void updateReservation(Connection con, Scanner scan) {
        try { 
        	System.out.println("Enter Reservation ID to update:");
        	int reservationId=scan.nextInt();
        	scan.nextLine();
        	
        	if(!reservationExists(con, reservationId)) {
        		System.out.println("Reservation not found for the given ID");
        		return;
        	}
        	System.out.println("Enter new guest name");
        	String newGuestName=scan.nextLine();
        	System.out.println("Enter new room number");
        	int newRoomNumber=scan.nextInt();
        	String newContactNumber=scan.next();
        	
        	 String sql = "UPDATE reservations SET guest_name = '" + newGuestName + "', " +
                     "room_number = " + newRoomNumber + ", " +
                     "contact_number = '" + newContactNumber + "' " +
                     "WHERE reservation_id = " + reservationId;
        	 
        	  try (Statement statement = con.createStatement()) {
                  int affectedRows = statement.executeUpdate(sql);
                  
                  if(affectedRows >0) {
                	  System.out.println("Reservation updated successfully");
                  }
                  else {
                	  System.out.println("Reservation update failed");
                  }
			} 			
		} catch (Exception e) {
			e.printStackTrace();
		}
    }

    private static void deleteReservation(Connection con, Scanner scan) {
    	try {
            System.out.print("Enter reservation ID to delete: ");
            int reservationId = scan.nextInt();

            if (!reservationExists(con, reservationId)) {
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            String sql = "DELETE FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = con.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation deleted successfully!");
                } else {
                    System.out.println("Reservation deletion failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static boolean reservationExists(Connection con, int reservationId) {
        try {
            String sql = "SELECT reservation_id FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = con.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                return resultSet.next(); // If there's a result, the reservation exists
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle database errors as needed
        }
    }   

    private static void exit() throws InterruptedException {
        System.out.print("Exiting system");
        int i = 3;
        while (i != 0) {
            System.out.print(".");
            Thread.sleep(1000);
            i--;
        }
        System.out.println();
        System.out.println("\nThank you for using Hotel Management System!");
    }
}
