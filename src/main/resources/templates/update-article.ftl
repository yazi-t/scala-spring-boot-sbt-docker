<!DOCTYPE html>
<html lang="en">
<head>
    <script type="text/javascript"
            src="${request.contextPath}/webjars/bootstrap/5.3.3/js/bootstrap.bundle.min.js"></script>
    <link href="${request.contextPath}/webjars/bootstrap/5.3.3/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${request.contextPath}/webjars/bootstrap-icons/1.11.3/font/bootstrap-icons.css">
    <title>Update article</title>
</head>

<body>
<div class="container-fluid">
    <h1>Update article</h1>

    <form action="/article/save" method="post">

        <input type="hidden" name="id" value="${article.getId()}">

        <div class="form-group p-3">
            <label for="in-title">Title</label>
            <input type="text" id="in-title" class="form-control" name="title" value="${article.getTitle()}"/>
        </div>

        <div class="form-group">
            <label for="txt-content">Content</label>
            <textarea class="form-control" id="txt-content" rows="8" placeholder="Type your article here."
                      name="content">${article.getContent()}</textarea>
        </div>

        <div class="p-3">
            <input type="submit" class="btn btn-outline-dark" value="Save"/>
        </div>

    </form>
</div>

</body>

</html>