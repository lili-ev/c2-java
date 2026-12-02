package ma.projet.entities;

public class Vehicule{
	
	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean disponible;
	
	public abstract double calculerCout (int nbJours);
	

}
