data class Employee(val name: String, val salary: Int?)
data class Department(val name: String, val employees: List<Employee>?)
data class Company(val name: String, val departments: List<Department>?)

fun analyzeCompany(company: Company?): String {
     return company?.let {
        return with(it) {
            if (departments.isNullOrEmpty()) {
                "No departments"
            } else {
                with(departments) {
                    val sb = StringBuilder()
                    for (department in this) {
                        if (department.employees.isNullOrEmpty()) {
                            sb.append("${department.name}: no employees")
                        } else {
                            val listOfHighestSalary = mutableMapOf<String, Int>()
                            for (employee in department.employees){
                                if (employee.salary == null) continue
                                else{
                                    listOfHighestSalary[employee.name] = employee.salary
                                }
                            }
                            if (listOfHighestSalary.isEmpty()){
                                sb.append("${department.name}: no salaries")
                            } else{
                                sb.append("${department.name}: top earner ${listOfHighestSalary.maxBy { it.value }.key} with ${listOfHighestSalary.maxOf { it.value }}")
                            }

                        }
                    }
                    sb.toString()
                }
            }
        }
    } ?: "No company"

}

fun main(){
    println(analyzeCompany(null))
}