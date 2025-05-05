<<<<<<< HEAD
package ESS_Side;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import CommonClasses.ProductionExcelFIleHandler;

public class Sanction_Approval_Flow_Multi_Level {
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	public static int totalLevels =0;

	public static Sanction_Approval_Flow_Multi_Level Sanction_Approval_Flow_Multi_Level = new Sanction_Approval_Flow_Multi_Level();


	private static boolean topoSort(String current, Map<String, List<String>> dependencies,
			Set<String> visited, Set<String> visiting, List<String> result) {
		if (visiting.contains(current)) return false; // cycle
		if (visited.contains(current)) return true;

		visiting.add(current);
		for (String dep : dependencies.getOrDefault(current, Collections.emptyList())) {
			if (!topoSort(dep, dependencies, visited, visiting, result)) return false;
		}
		visiting.remove(current);
		visited.add(current);
		result.add(current);
		return true;
	}

	public void Executor_ESS_Sanction_Apporval() throws Exception  {
		Class<?> testClass = Class.forName("ESS_Side.ESS_Sanction_Application_Approval");
		Object instance = testClass.getDeclaredConstructor().newInstance();

		// Map of method name -> Method object
		Map<String, Method> testMethods = new HashMap<>();
		// Dependency graph
		Map<String, List<String>> dependencies = new HashMap<>();
		// Reverse dependencies (used for topological sort)
		Map<String, List<String>> dependents = new HashMap<>();

		for (Method method : testClass.getDeclaredMethods()) {
			if (method.isAnnotationPresent(Test.class)) {
				String name = method.getName();
				testMethods.put(name, method);

				Test testAnnotation = method.getAnnotation(Test.class);
				String[] dependsOn = testAnnotation.dependsOnMethods();

				dependencies.put(name, Arrays.asList(dependsOn));
				for (String dep : dependsOn) {
					dependents.computeIfAbsent(dep, k -> new ArrayList<>()).add(name);
				}
			}
		}

		// Topological sort to determine execution order
		List<String> executionOrder = new ArrayList<>();
		Set<String> visited = new HashSet<>();
		Set<String> visiting = new HashSet<>();

		for (String method : testMethods.keySet()) {
			if (!visited.contains(method)) {
				if (!topoSort(method, dependencies, visited, visiting, executionOrder)) {
					throw new RuntimeException("Cyclic dependency detected!");
				}
			}
		}

		// Execute methods in sorted order
		for (String methodName : executionOrder) {
			Method method = testMethods.get(methodName);
			System.out.println("Executing: " + methodName);
			method.invoke(instance);
		}
	}



	@Test
	public static void Approvals() throws Exception {
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");        
		totalLevels =(int) Sanction_Application_Creation.getRow(12).getCell(1).getNumericCellValue();
		

		for(int i=1;i<=totalLevels;i++) {
			//int approverLevelFromExcel =(int) Sanction_Application_Creation.getRow(12+i).getCell(2).getNumericCellValue();
			ESS_Sanction_Application_Approval.Level = i;
			Sanction_Approval_Flow_Multi_Level.Executor_ESS_Sanction_Apporval();
		}
	}
	


}
=======
package ESS_Side;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import CommonClasses.ProductionExcelFIleHandler;

public class Sanction_Approval_Flow_Multi_Level {
	public static ProductionExcelFIleHandler ex = new ProductionExcelFIleHandler();

	public static int totalLevels =0;

	public static Sanction_Approval_Flow_Multi_Level Sanction_Approval_Flow_Multi_Level = new Sanction_Approval_Flow_Multi_Level();


	private static boolean topoSort(String current, Map<String, List<String>> dependencies,
			Set<String> visited, Set<String> visiting, List<String> result) {
		if (visiting.contains(current)) return false; // cycle
		if (visited.contains(current)) return true;

		visiting.add(current);
		for (String dep : dependencies.getOrDefault(current, Collections.emptyList())) {
			if (!topoSort(dep, dependencies, visited, visiting, result)) return false;
		}
		visiting.remove(current);
		visited.add(current);
		result.add(current);
		return true;
	}

	public void Executor_ESS_Sanction_Apporval() throws Exception  {
		Class<?> testClass = Class.forName("ESS_Side.ESS_Sanction_Application_Approval");
		Object instance = testClass.getDeclaredConstructor().newInstance();

		// Map of method name -> Method object
		Map<String, Method> testMethods = new HashMap<>();
		// Dependency graph
		Map<String, List<String>> dependencies = new HashMap<>();
		// Reverse dependencies (used for topological sort)
		Map<String, List<String>> dependents = new HashMap<>();

		for (Method method : testClass.getDeclaredMethods()) {
			if (method.isAnnotationPresent(Test.class)) {
				String name = method.getName();
				testMethods.put(name, method);

				Test testAnnotation = method.getAnnotation(Test.class);
				String[] dependsOn = testAnnotation.dependsOnMethods();

				dependencies.put(name, Arrays.asList(dependsOn));
				for (String dep : dependsOn) {
					dependents.computeIfAbsent(dep, k -> new ArrayList<>()).add(name);
				}
			}
		}

		// Topological sort to determine execution order
		List<String> executionOrder = new ArrayList<>();
		Set<String> visited = new HashSet<>();
		Set<String> visiting = new HashSet<>();

		for (String method : testMethods.keySet()) {
			if (!visited.contains(method)) {
				if (!topoSort(method, dependencies, visited, visiting, executionOrder)) {
					throw new RuntimeException("Cyclic dependency detected!");
				}
			}
		}

		// Execute methods in sorted order
		for (String methodName : executionOrder) {
			Method method = testMethods.get(methodName);
			System.out.println("Executing: " + methodName);
			method.invoke(instance);
		}
	}



	@Test
	public static void Approvals() throws Exception {
		Sheet Sanction_Application_Creation = ex.SanctionApplicationGetSheet("Sanction_Application_Creation");        
		totalLevels =(int) Sanction_Application_Creation.getRow(12).getCell(1).getNumericCellValue();
		

		for(int i=1;i<=totalLevels;i++) {
			//int approverLevelFromExcel =(int) Sanction_Application_Creation.getRow(12+i).getCell(2).getNumericCellValue();
			ESS_Sanction_Application_Approval.Level = i;
			Sanction_Approval_Flow_Multi_Level.Executor_ESS_Sanction_Apporval();
		}
	}
	


}
>>>>>>> e4eb1eb381f1529a4ae80be7f394e2c4f5a73425
