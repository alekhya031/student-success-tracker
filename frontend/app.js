const apiBaseUrl = "http://localhost:8080/api";

async function loadDashboard() {
    try {
        const response = await fetch(`${apiBaseUrl}/dashboard`);
        const data = await response.json();

        document.getElementById("totalStudents").textContent = data.totalStudents;
        document.getElementById("atRiskStudents").textContent = data.atRiskStudents;
        document.getElementById("averageAttendance").textContent = `${Number(data.averageAttendance).toFixed(1)}%`;
        document.getElementById("averageScore").textContent = Number(data.averageScore).toFixed(1);
    } catch (error) {
        console.error("Unable to load dashboard", error);
    }
}

async function loadStudents() {
    const tableBody = document.getElementById("studentTableBody");
    if (!tableBody) {
        return;
    }

    try {
        const response = await fetch(`${apiBaseUrl}/students`);
        const students = await response.json();
        tableBody.innerHTML = "";

        students.forEach(student => {
            const averageScore = ((student.mathScore + student.scienceScore + student.englishScore) / 3).toFixed(1);
            const row = document.createElement("tr");
            row.innerHTML = `
                <td>${student.fullName}</td>
                <td>${student.email}</td>
                <td>${student.programName}</td>
                <td>${student.attendancePercentage}%</td>
                <td>${averageScore}</td>
                <td>${getRiskBadge(student.riskLevel)}</td>
                <td><button class="btn btn-sm btn-outline-danger" onclick="deleteStudent(${student.id})">Delete</button></td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error("Unable to load students", error);
    }
}

function getRiskBadge(riskLevel) {
    if (riskLevel === "HIGH") {
        return '<span class="badge-high">HIGH</span>';
    }
    if (riskLevel === "MEDIUM") {
        return '<span class="badge-medium">MEDIUM</span>';
    }
    return '<span class="badge-low">LOW</span>';
}

async function deleteStudent(id) {
    const confirmed = confirm("Do you want to delete this student?");
    if (!confirmed) {
        return;
    }

    await fetch(`${apiBaseUrl}/students/${id}`, {
        method: "DELETE"
    });

    loadStudents();
}

const studentForm = document.getElementById("studentForm");
if (studentForm) {
    studentForm.addEventListener("submit", async function (event) {
        event.preventDefault();

        const payload = {
            fullName: document.getElementById("fullName").value,
            email: document.getElementById("email").value,
            programName: document.getElementById("programName").value,
            attendancePercentage: Number(document.getElementById("attendancePercentage").value),
            mathScore: Number(document.getElementById("mathScore").value),
            scienceScore: Number(document.getElementById("scienceScore").value),
            englishScore: Number(document.getElementById("englishScore").value)
        };

        try {
            const response = await fetch(`${apiBaseUrl}/students`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(payload)
            });

            if (response.ok) {
                document.getElementById("messageBox").innerHTML = '<div class="alert alert-success">Student saved successfully.</div>';
                studentForm.reset();
            } else {
                document.getElementById("messageBox").innerHTML = '<div class="alert alert-danger">Unable to save student.</div>';
            }
        } catch (error) {
            document.getElementById("messageBox").innerHTML = '<div class="alert alert-danger">Something went wrong.</div>';
        }
    });
}
