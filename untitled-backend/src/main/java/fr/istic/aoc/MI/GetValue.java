package fr.istic.aoc.MI;

import java.util.concurrent.Callable;

import fr.istic.aoc.capteur.CapteurAsync;

public class GetValue implements Callable<Integer> {
	
	private CapteurAsync canal;
	
	public GetValue(CapteurAsync canal) {
		this.canal = canal;
	}
	
	@Override
	public Integer call() throws Exception {
		return canal.getCurrentValue();
	}

}
