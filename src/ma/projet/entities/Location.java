package ma.projet.entities;

public class Location {
	private int id;
	private Client client;
	private Vehicule veicule;
	private int nbJours;

	public Location(int id, Client client, Vehicule veicule, int nbJours) {
		this.id = id;
		this.client = client;
		this.veicule = veicule;
		this.nbJours = nbJours;
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", client=" + client + ", veicule=" + veicule + ", nbJours=" + nbJours + "]";
	}

}
