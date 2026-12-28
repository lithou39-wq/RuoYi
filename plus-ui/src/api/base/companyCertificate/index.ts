import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CompanyCertificateVO, CompanyCertificateForm, CompanyCertificateQuery } from '@/api/base/companyCertificate/types';

/**
 * 查询企业资质信息列表
 * @param query
 * @returns {*}
 */

export const listCompanyCertificate = (query?: CompanyCertificateQuery): AxiosPromise<CompanyCertificateVO[]> => {
  return request({
    url: '/base/companyCertificate/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询企业资质信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllCompanyCertificate = (query?: CompanyCertificateQuery): AxiosPromise<CompanyCertificateVO[]> => {
  return request({
    url: '/base/companyCertificate/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询企业资质信息详细
 * @param id
 */
export const getCompanyCertificate = (id: string | number): AxiosPromise<CompanyCertificateVO> => {
  return request({
    url: '/base/companyCertificate/' + id,
    method: 'get'
  });
};

/**
 * 新增企业资质信息
 * @param data
 */
export const addCompanyCertificate = (data: CompanyCertificateForm) => {
  return request({
    url: '/base/companyCertificate',
    method: 'post',
    data: data
  });
};

/**
 * 修改企业资质信息
 * @param data
 */
export const updateCompanyCertificate = (data: CompanyCertificateForm) => {
  return request({
    url: '/base/companyCertificate',
    method: 'put',
    data: data
  });
};

/**
 * 删除企业资质信息
 * @param id
 */
export const delCompanyCertificate = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/companyCertificate/' + id,
    method: 'delete'
  });
};
