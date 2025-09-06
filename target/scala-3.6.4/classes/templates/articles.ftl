<!DOCTYPE html>
<html lang="en">
<head>
    <title>Spring Boot FreeMarker Example</title>

    <script type="text/javascript"
            src="${request.contextPath}/webjars/bootstrap/5.3.3/js/bootstrap.bundle.min.js"></script>
    <link href="${request.contextPath}/webjars/bootstrap/5.3.3/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${request.contextPath}/webjars/bootstrap-icons/1.11.3/font/bootstrap-icons.css">
</head>
<body>
<div class="container-fluid">
    <h1>Articles</h1>

    <a type="button" href="/article/create" class="btn btn-outline-primary btn-sm">
        <i class="bi bi-plus"></i>
    </a>

    <div>
        <#list articles as article>
            <div>
                <h3>${article.getTitle()}
                    <a type="button" href="/article/edit/${article.getId()}" class="btn btn-outline-primary btn-sm">
                        <i class="bi bi-pencil"></i>
                    </a>
                    <a type="button" href="/article/delete/${article.getId()}" class="btn btn-outline-primary btn-sm">
                        <i class="bi bi-trash"></i>
                    </a>
                </h3>
                <p>${article.getContent()}</p>
            </div>
        <#else>
            <div>No articles found.</div>
        </#list>

    </div>
</div>
</body>
</html>