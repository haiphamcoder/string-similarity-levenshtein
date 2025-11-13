# Thuật toán Levenshtein Distance

## Giới thiệu

Thuật toán **Levenshtein Distance** (còn gọi là Edit Distance) đo lường sự khác nhau giữa hai chuỗi ký tự bằng cách đếm số phép biến đổi tối thiểu cần thực hiện để biến chuỗi thứ nhất thành chuỗi thứ hai. Ba phép biến đổi cơ bản:

- Chèn thêm một ký tự.
- Xóa một ký tự.
- Thay thế một ký tự thành ký tự khác.

Giá trị khoảng cách càng nhỏ thì hai chuỗi càng giống nhau; khoảng cách bằng 0 nghĩa là hai chuỗi giống hệt.

## Nguyên lý hoạt động

Thuật toán sử dụng quy hoạch động (dynamic programming) để xây dựng một ma trận `dp` kích thước `(n + 1) x (m + 1)` với `n` và `m` lần lượt là độ dài của hai chuỗi `s1` và `s2`. Ý tưởng:

- `dp[i][j]` là khoảng cách tối thiểu giữa tiền tố `s1[0..i-1]` và `s2[0..j-1]`.
- Hàng và cột đầu tiên biểu diễn việc biến đổi từ/đến chuỗi rỗng.
- Công thức chuyển trạng thái:

```text
dp[i][j] = min(
    dp[i-1][j] + 1,            // Xóa từ s1
    dp[i][j-1] + 1,            // Chèn vào s1
    dp[i-1][j-1] + cost)       // Thay thế (cost = 0 nếu ký tự giống nhau, ngược lại cost = 1)
```

## Quy trình từng bước

1. **Chuẩn hóa chuỗi** (tùy yêu cầu). Ví dụ: chuyển về chữ thường, loại bỏ khoảng trắng thừa để giảm nhiễu.
2. **Khởi tạo ma trận** `dp` với kích thước `(n + 1) x (m + 1)`.
3. **Gán giá trị đường biên**:
   - `dp[i][0] = i`: cần `i` phép xóa để biến chuỗi độ dài `i` về rỗng.
   - `dp[0][j] = j`: cần `j` phép chèn để biến chuỗi rỗng thành chuỗi độ dài `j`.
4. **Duyệt qua ma trận**:
   - Với mỗi `i` từ `1..n` và `j` từ `1..m`, tính `cost`.
   - Cập nhật `dp[i][j]` theo công thức ở trên.
5. **Kết quả cuối cùng** nằm tại `dp[n][m]`.

## Ví dụ minh họa

Xét `s1 = "kitten"` và `s2 = "sitting"`. Ma trận `dp` (đơn giản hóa) sau khi tính xong:

|    |  ∅ | s | i | t | t | i | n | g |
|----|----|---|---|---|---|---|---|---|
| ∅  | 0  | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
| k  | 1  | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
| i  | 2  | 2 | 1 | 2 | 3 | 4 | 5 | 6 |
| t  | 3  | 3 | 2 | 1 | 2 | 3 | 4 | 5 |
| t  | 4  | 4 | 3 | 2 | 1 | 2 | 3 | 4 |
| e  | 5  | 5 | 4 | 3 | 2 | 2 | 3 | 4 |
| n  | 6  | 6 | 5 | 4 | 3 | 3 | 2 | 3 |

Giá trị `dp[6][7] = 3` nghĩa là cần 3 phép biến đổi: thay `k` → `s`, thay `e` → `i`, chèn thêm `g`.

### Ví dụ với dữ liệu tiếng Việt

```
s1 = "Cong Ty Co Phan A"
s2 = "Công ty cổ phần A"
```

Nếu chuẩn hóa (lowercase + trim) trước khi tính, ta có thể giảm ảnh hưởng của việc khác biệt chữ hoa/chữ thường và khoảng trắng dư. Các ký tự có dấu vẫn được xem là khác nhau, nên thuật toán sẽ đếm số phép thay thế cần thiết. Việc chuẩn hóa sâu hơn (ví dụ loại dấu hoặc so sánh theo chuẩn Unicode NFC/NFD) tùy thuộc yêu cầu bài toán.

## Mã giả (pseudocode)

```pseudo
function levenshteinDistance(s1, s2):
    str1 ← normalize(s1)
    str2 ← normalize(s2)
    n ← length(str1)
    m ← length(str2)

    if n = 0 then return m
    if m = 0 then return n

    dp ← matrix (n + 1) x (m + 1)

    for i from 0 to n:
        dp[i][0] ← i
    for j from 0 to m:
        dp[0][j] ← j

    for i from 1 to n:
        for j from 1 to m:
            cost ← 0 if str1[i-1] = str2[j-1] else 1
            dp[i][j] ← min(
                dp[i-1][j] + 1,
                dp[i][j-1] + 1,
                dp[i-1][j-1] + cost
            )

    return dp[n][m]
```

## Độ phức tạp

- **Thời gian**: `O(n * m)` vì cần duyệt toàn bộ ma trận.
- **Không gian**: `O(n * m)` cho ma trận đầy đủ. Có thể giảm xuống `O(min(n, m))` nếu chỉ lưu một hàng (hoặc cột) tại mỗi thời điểm.

## Tính điểm tương đồng

Khoảng cách có thể chuyển đổi thành điểm tương đồng (similarity) trong đoạn `[0, 1]`:

```
similarity = 1 - (distance / max(|s1|, |s2|))
```

Điều này cho phép so sánh trực quan hơn, đặc biệt khi tích hợp vào hệ thống đánh giá mức độ giống nhau giữa các bản ghi.

## Hiện thực trong dự án

Lớp `Main` cung cấp hai phương thức:

- `calculateLevenshteinDistance(String s1, String s2)`: trả về khoảng cách Levenshtein giữa hai chuỗi sau khi chuẩn hóa về chữ thường và loại bỏ khoảng trắng dư.
- `calculateSimilarity(String s1, String s2)`: chuyển đổi khoảng cách thành điểm tương đồng trong đoạn `[0.0, 1.0]`.

Đoạn mã demo trong `main` minh họa cách sử dụng hai hàm này với ba chuỗi mẫu.

## Hướng dẫn chạy thử

```
mvn clean compile exec:java -Dexec.mainClass="io.github.haiphamcoder.Main"
```

Kết quả hiển thị khoảng cách và điểm tương đồng cho cặp chuỗi được cấu hình trong phương thức `main`.

## Tài liệu tham khảo

- Vladimir I. Levenshtein, “Binary codes capable of correcting deletions, insertions, and reversals”, Soviet Physics Doklady, 1966.
- [Wikipedia: Levenshtein distance](https://en.wikipedia.org/wiki/Levenshtein_distance)
- Các biến thể tối ưu hóa: Damerau-Levenshtein Distance, Optimal String Alignment.
