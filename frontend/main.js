const API_URL = 'http://localhost:8080/api/users';

// 頁面開啟時自動載入清單
window.onload = fetchMembers;

// 1. 讀取清單
async function fetchMembers() {
    try {
        const response = await fetch(API_URL);
        const data = await response.json();
        const listContainer = document.getElementById('listContainer');
        
        listContainer.innerHTML = data.map(m => `
            <div class="member-item">
                <div class="member-info">
                    <strong>${m.name}</strong> (${m.email}) <br>
                    <small>資料庫 ID: ${m.id}</small>
                </div>
                <div class="member-actions">
                    <button class="btn-edit" onclick="prepareEdit(${m.id}, '${m.name}', '${m.email}')">編輯</button>
                    <button class="btn-delete" onclick="deleteMember(${m.id})">刪除</button>
                </div>
            </div>
        `).join('');
    } catch (error) {
        console.error('讀取失敗:', error);
    }
}

// 2. 處理表單提交 (判斷新增或修改)
async function handleSubmit() {
    const id = document.getElementById('memberId').value;
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;

    if (!name || !email) return alert('請填寫完整資訊');

    const memberData = { name, email };

    try {
        const url = id ? `${API_URL}/${id}` : API_URL;
        const method = id ? 'PUT' : 'POST';

        const response = await fetch(url, {
            method: method,
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(memberData)
        });

        if (response.ok) {
            resetForm();
            fetchMembers();
        }
    } catch (error) {
        alert('操作失敗，請檢查後端連線');
    }
}

// 3. 進入編輯模式
function prepareEdit(id, name, email) {
    document.getElementById('memberId').value = id;
    document.getElementById('name').value = name;
    document.getElementById('email').value = email;
    document.getElementById('submitBtn').innerText = '儲存修改';
    document.getElementById('cancelBtn').style.display = 'inline-block';
}

// 4. 重置表單
function resetForm() {
    document.getElementById('memberId').value = '';
    document.getElementById('name').value = '';
    document.getElementById('email').value = '';
    document.getElementById('submitBtn').innerText = '新增成員';
    document.getElementById('cancelBtn').style.display = 'none';
}

// 5. 刪除成員
async function deleteMember(id) {
    if (!confirm(`確定要刪除 ID 為 ${id} 的成員嗎？`)) return;
    try {
        const response = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
        if (response.ok) fetchMembers();
    } catch (error) {
        console.error('刪除錯誤:', error);
    }
} // <--- 確保這類結尾括號沒有漏掉