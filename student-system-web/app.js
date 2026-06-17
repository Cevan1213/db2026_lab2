const API_BASE = 'http://localhost:8080/api';
let currentSelectedStudentId = null; 
let allStudentsCache = []; 

// 🔥 新增：加载全校所有的学院，并塞进下拉框
function initDropdowns() {
    fetch(`${API_BASE}/institutions/colleges`).then(res=>res.json()).then(data => {
        let options = '<option value="">--请选择学院--</option>';
        data.forEach(c => options += `<option value="${c.collegeId}">${c.collegeName}</option>`);
        document.getElementById('sCollege').innerHTML = options;
        document.getElementById('cCollege').innerHTML = options;
        document.getElementById('tNewCollege').innerHTML = options;
    });
}

// 🔥 新增：级联加载，当选中某个学院时，自动去加载该学院的专业
function cascadeMajors(collegeSelectId, majorSelectId) {
    const collegeId = document.getElementById(collegeSelectId).value;
    const majorSelect = document.getElementById(majorSelectId);
    if(!collegeId) { majorSelect.innerHTML = '<option value="">--请先选择学院--</option>'; return; }

    fetch(`${API_BASE}/institutions/colleges/${collegeId}/majors`).then(res=>res.json()).then(data => {
        let options = '<option value="">--请选择专业--</option>';
        data.forEach(m => options += `<option value="${m.majorId}">${m.majorName}</option>`);
        majorSelect.innerHTML = options;
    });
}

function switchPanel(panelId, element) {
    document.querySelectorAll('.panel').forEach(p => p.classList.remove('active'));
    document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));
    document.getElementById(panelId).classList.add('active');
    element.classList.add('active');
    if(panelId === 'studentPanel') loadStudents();
    if(panelId === 'coursePanel') loadCourses();
}

function loadStudents() {
    fetch(`${API_BASE}/students`).then(res => res.json()).then(data => {
        allStudentsCache = data;
        const tbody = document.getElementById('studentTableBody'); tbody.innerHTML = '';
        data.forEach(s => {
            const avatarHtml = s.avatarPath ? `<img src="${s.avatarPath}" style="width: 35px; height: 45px; object-fit: cover;">` : '[无]';
            // 安全读取外键对象：s.major 及其内部的 collegeName
            const collegeName = s.major && s.major.college ? s.major.college.collegeName : '-';
            const majorName = s.major ? s.major.majorName : '-';
            
            tbody.innerHTML += `<tr>
                <td>${s.studentId}</td><td>${avatarHtml}</td><td><strong>${s.name}</strong></td>
                <td><span style="font-size:12px;color:#718096;">${collegeName}<br>${majorName} - ${s.className || '-'}</span></td>
                <td>
                    <button style="padding:4px 8px; font-size:12px; background:#2ecc71;" onclick="openDetailBag('${s.studentId}')">档案袋</button>
                    <button class="btn-danger" style="padding:4px 8px; font-size:12px;" onclick="deleteStudent('${s.studentId}')">删除</button>
                </td>
            </tr>`;
        });
    });
}

function saveStudent() {
    const student = {
        studentId: document.getElementById('sId').value,
        name: document.getElementById('sName').value,
        gender: document.getElementById('sGender').value,
        major: { majorId: document.getElementById('sMajor').value }, // 🔥 外键对象赋值
        className: document.getElementById('sClassName').value,
        politicalStatus: document.getElementById('sPoliticalStatus').value,
        birthDate: document.getElementById('sBirthDate').value,
        nativePlace: document.getElementById('sNativePlace').value,
        ethnicity: document.getElementById('sEthnicity').value,
        idCard: document.getElementById('sIdCard').value,
        phone: document.getElementById('sPhone').value
    };
    if(!student.studentId || !student.major.majorId) return alert('学号和专业必须填写！');

    fetch(`${API_BASE}/students`, {
        method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(student)
    }).then(() => { alert('学籍档案保存成功！'); loadStudents(); });
}

function deleteStudent(id) {
    if(confirm(`警告：级联删除事务测试！`)) {
        fetch(`${API_BASE}/students/${id}`, { method: 'DELETE' }).then(() => { alert('级联删除成功！'); document.getElementById('detailBag').style.display = 'none'; loadStudents(); });
    }
}

function openDetailBag(id) {
    currentSelectedStudentId = id; const s = allStudentsCache.find(item => item.studentId === id); if(!s) return;
    document.getElementById('detailBag').style.display = 'block';
    document.getElementById('bagTitle').innerText = `【${s.name}】的档案`;
    document.getElementById('bagImg').src = s.avatarPath || '';

    const collegeName = s.major && s.major.college ? s.major.college.collegeName : '-';
    const majorName = s.major ? s.major.majorName : '-';

    document.getElementById('subContentInfo').innerHTML = `
        <p><b>学号：</b>${s.studentId}</p> <p><b>姓名：</b>${s.name} (${s.gender})</p>
        <p><b>学院：</b>${collegeName}</p> <p><b>专业/班级：</b>${majorName}/${s.className || '-'}</p>
        <p><b>身份证号：</b>${s.idCard || '-'}</p> <p><b>手机号：</b>${s.phone || '-'}</p>
    `;
    switchSubTab('info');
}

function switchSubTab(tabName) {
    document.querySelectorAll('.sub-tab').forEach(t => t.classList.remove('active'));
    document.querySelectorAll('.sub-content').forEach(c => c.classList.remove('active'));
    if(tabName === 'info') { document.getElementById('tabInfoBtn').classList.add('active'); document.getElementById('subContentInfo').classList.add('active'); } 
    else if(tabName === 'reward') { document.getElementById('tabRewardBtn').classList.add('active'); document.getElementById('subContentReward').classList.add('active'); loadRewardList(); } 
    else if(tabName === 'transfer') { document.getElementById('tabTransferBtn').classList.add('active'); document.getElementById('subContentTransfer').classList.add('active'); loadTransferList(); }
}

function uploadBagAvatar() {
    const fileInput = document.getElementById('bagFile'); if(!currentSelectedStudentId || fileInput.files.length === 0) return alert('请选择照片！');
    const formData = new FormData(); formData.append('file', fileInput.files[0]);
    fetch(`${API_BASE}/students/${currentSelectedStudentId}/avatar`, { method: 'POST', body: formData }).then(res => { if(res.ok) { alert('成功！'); loadStudents(); setTimeout(() => openDetailBag(currentSelectedStudentId), 300); } });
}

function loadRewardList() {
    fetch(`${API_BASE}/students/${currentSelectedStudentId}/rewards`).then(res => res.json()).then(data => {
        const tbody = document.getElementById('rewardTableBody'); tbody.innerHTML = '';
        data.forEach(r => { tbody.innerHTML += `<tr><td>${r.recordDate}</td><td><b>${r.type}</b></td><td>${r.description}</td></tr>`; });
    });
}
function addRewardRecord() {
    const reward = { type: document.getElementById('rType').value, description: document.getElementById('rDesc').value, recordDate: document.getElementById('rDate').value };
    fetch(`${API_BASE}/students/${currentSelectedStudentId}/rewards`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(reward) }).then(() => { loadRewardList(); });
}

function loadTransferList() {
    fetch(`${API_BASE}/students/${currentSelectedStudentId}/transfers`).then(res => res.json()).then(data => {
        const tbody = document.getElementById('transferTableBody'); tbody.innerHTML = '';
        data.forEach(t => { 
            const oldName = t.oldMajor ? t.oldMajor.majorName : '未知';
            const newName = t.newMajor ? t.newMajor.majorName : '未知';
            const newColName = t.newMajor && t.newMajor.college ? t.newMajor.college.collegeName : '未知';
            tbody.innerHTML += `<tr><td>${t.applyDate}</td><td><span style="color:#7f8c8d;">${oldName}</span> ➡️ <br><b>${newName}</b><br><span style="color:#7f8c8d;">(${newColName} - ${t.newClassName})</span></td><td><span style="color:green">${t.status}</span></td></tr>`; 
        });
    });
}

function addTransferRecord() {
    const xfer = {
        newMajor: { majorId: document.getElementById('tNewMajor').value }, // 外键对象传递
        newClassName: document.getElementById('tNewClass').value,
        applyDate: document.getElementById('tDate').value
    };
    if(!xfer.newMajor.majorId) return alert('请选择新专业！');
    fetch(`${API_BASE}/students/${currentSelectedStudentId}/transfers`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(xfer) })
        .then(() => { alert('办理完毕！'); loadTransferList(); loadStudents(); setTimeout(() => openDetailBag(currentSelectedStudentId), 300); });
}

function loadCourses() {
    fetch(`${API_BASE}/courses`).then(res => res.json()).then(data => {
        const tbody = document.getElementById('courseTableBody'); tbody.innerHTML = '';
        data.forEach(c => {
            const colName = c.major && c.major.college ? c.major.college.collegeName : '-';
            const majName = c.major ? c.major.majorName : '-';
            tbody.innerHTML += `<tr><td>${c.courseId}</td><td><b>${c.courseName}</b></td><td><span style="font-size:12px;">${colName}<br>${majName}</span></td><td>${c.credits}</td><td>${c.semester}</td></tr>`;
        });
    });
}
function saveCourse() {
    const course = {
        courseId: document.getElementById('cId').value,
        courseName: document.getElementById('cName').value,
        major: { majorId: document.getElementById('cMajor').value },
        credits: document.getElementById('cCredits').value,
        semester: document.getElementById('cSemester').value
    };
    fetch(`${API_BASE}/courses`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(course) }).then(() => { alert('成功！'); loadCourses(); });
}

function saveGrade() {
    const grade = { studentId: document.getElementById('gStudentId').value, courseId: document.getElementById('gCourseId').value, score: document.getElementById('gScore').value || null };
    fetch(`${API_BASE}/grades`, { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(grade) })
        .then(async res => { if(res.ok) alert('登分成功！'); else alert('❌ ' + await res.text()); });
}

function searchGrades() {
    const stuId = document.getElementById('searchStudentId').value;
    fetch(`${API_BASE}/grades/student/${stuId}`).then(res => res.json()).then(data => {
        const tbody = document.getElementById('gradeTableBody'); tbody.innerHTML = '';
        if(data.length === 0) { tbody.innerHTML = `<tr><td colspan="3">无记录</td></tr>`; return; }
        data.forEach(g => { tbody.innerHTML += `<tr><td>${g.studentId}</td><td>${g.courseId}</td><td><strong style="color:${g.score < 60 ? 'red' : 'green'}">${g.score !== null ? g.score : '未出分'}</strong></td></tr>`; });
    });
}

function loadCourseReport() {
    const cId = document.getElementById('reportCourseId').value;
    fetch(`${API_BASE}/grades/course/${cId}/report`).then(res => res.json()).then(data => {
        const tbody = document.getElementById('reportTableBody'); tbody.innerHTML = '';
        if(data.length === 0 || !data[0]) { tbody.innerHTML = `<tr><td colspan="5">无</td></tr>`; return; }
        const r = data[0]; tbody.innerHTML = `<tr><td><strong>${r['课程名称'] || cId}</strong></td><td>${r['选课人数'] || 0}人</td><td>${r['平均分'] || '0'}分</td><td>${r['最高分'] || '0'}分</td><td><span style="color:green;font-weight:bold;">${r['及格率'] || '0%'}</span></td></tr>`;
    });
}
function loadStudentCredits() {
    const sId = document.getElementById('creditStudentId').value;
    fetch(`${API_BASE}/grades/student/${sId}/total-credits`).then(res => res.text()).then(c => document.getElementById('creditResult').innerHTML = `🎓 学分：<span style="color:#e67e22;font-size:24px;">${c || 0.0}</span> 分`);
}

// 启动时自动加载学院和专业下拉框数据
window.onload = () => {
    initDropdowns();
    loadStudents();
};