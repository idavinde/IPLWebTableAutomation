package com.ipl.automation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IPLAutomation {
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(options);
		
		wd.get("https://www.iplt20.com/points-table/men");
		
		WebDriverWait wait = new WebDriverWait(wd,Duration.ofSeconds(30)); 
		
		By tabelLocator = By.className("ih-td-tab");
		
		WebElement tabel = wait.until(ExpectedConditions.visibilityOfElementLocated(tabelLocator));
		
		By tbodyLocator = By.id("pointsdata");
		
		WebElement tbody = tabel.findElement(tbodyLocator);
		
		By tableRowLocator = By.tagName("tr");
		List<WebElement>tableRowList =  tbody.findElements(tableRowLocator);
		
		List<Team> teamList = new ArrayList<Team>();
		
		for(WebElement row: tableRowList) {
			
			By tableDataRowLocator = By.tagName("td");
			List<WebElement> tableDataList= row.findElements(tableDataRowLocator);
			
			//for(WebElement tableData: tableDataList) {
				
				Team team = new Team(tableDataList.get(0).getText(),
						tableDataList.get(2).getText(),
						Double.parseDouble(tableDataList.get(7).getText()),
						Integer.parseInt(tableDataList.get(10).getText()));
				
				teamList.add(team);
			//}
		}
		
		int maxPoint = teamList.stream().mapToInt(i -> i.getPoints()).max().orElse(0);
		
		teamList.stream().filter(i -> i.getPoints()==maxPoint).map(i->i.getTeamName()).forEach(i-> System.out.println(i));
		
		Team highestNrrTeam = teamList.stream().filter(i -> i.getPoints()==maxPoint).max(Comparator.comparingDouble(i -> i.getNrr())).orElse(null);
		
		System.out.println(highestNrrTeam);
		
	}
}
