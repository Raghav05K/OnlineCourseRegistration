package online.entity;

import java.time.LocalDate;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Online {
	
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		
		private String stdName;
		
		private  String courceName;
		
		private LocalDate regiDate;
		
		private double fees;

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getStdName() {
			return stdName;
		}

		public void setStdName(String stdName) {
			this.stdName = stdName;
		}

		public String getCourceName() {
			return courceName;
		}

		public void setCourceName(String courceName) {
			this.courceName = courceName;
		}

		public LocalDate getRegiDate() {
			return regiDate;
		}

		public void setRegiDate(LocalDate regiDate) {
			this.regiDate = regiDate;
		}

		public double getFees() {
			return fees;
		}

		public void setFees(double fees) {
			this.fees = fees;
		}

		@Override
		public String toString() {
			return "On_Utility [id=" + id + ", stdName=" + stdName + ", courceName=" + courceName + ", regiDate=" + regiDate
					+ ", fees=" + fees + "]";
		}
		
		
		

}

